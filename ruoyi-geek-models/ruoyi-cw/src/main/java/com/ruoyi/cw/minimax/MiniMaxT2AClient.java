package com.ruoyi.cw.minimax;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.ruoyi.cw.minimax.req.T2ARequest;
import com.ruoyi.cw.minimax.resp.T2AResponse;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class MiniMaxT2AClient {
    private static final String API_URL = "https://api.minimaxi.com/v1/t2a_async_v2";
    private final String apiKey;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public MiniMaxT2AClient(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();
        // 配置ObjectMapper
        this.objectMapper = new ObjectMapper()
                // 设置命名策略为下划线命名法（与API返回一致）
                .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
                // 忽略未知字段（防止未来API新增字段导致解析失败）
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    /**
     * 发起异步语音合成请求
     *
     * @param request 语音合成请求参数
     * @return 任务创建响应
     * @throws Exception 请求失败时抛出异常
     */
    public T2AResponse createSpeechTask(T2ARequest request) throws Exception {
        // 将请求对象转换为JSON字符串
        String requestBody = objectMapper.writeValueAsString(request);
        System.out.println("请求参数: " + requestBody);

        // 构建HTTP请求
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .timeout(Duration.ofSeconds(60))
                .build();

        // 发送请求并获取响应
        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        // 打印原始响应，方便调试
        System.out.println("HTTP状态码: " + response.statusCode());
        System.out.println("原始响应: " + response.body());

        // 检查HTTP状态码
        if (response.statusCode() != 200) {
            throw new RuntimeException("API请求失败，状态码: " + response.statusCode() + ", 响应: " + response.body());
        }

        // 解析响应JSON
        try {
            return objectMapper.readValue(response.body(), T2AResponse.class);
        } catch (JsonProcessingException e) {
            System.err.println("JSON解析失败，响应内容: " + response.body());
            throw e;
        }
    }
}
