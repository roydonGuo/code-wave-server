package com.ruoyi.cw.minimax;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class MiniMaxFileDownloader {
    private static final String FILE_API_URL = "https://api.minimaxi.com/v1/files/%s/download";
    private final String apiKey;
    private final HttpClient httpClient;

    public MiniMaxFileDownloader(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newHttpClient();
    }

    /**
     * 下载生成的音频文件
     * @param fileId 文件ID
     * @param savePath 本地保存路径
     * @throws Exception 下载失败时抛出异常
     */
    public void downloadFile(String fileId, Path savePath) throws Exception {
        String url = String.format(FILE_API_URL, fileId);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiKey)
                .GET()
                .build();

        HttpResponse<InputStream> response = httpClient.send(request, HttpResponse.BodyHandlers.ofInputStream());

        if (response.statusCode() == 200) {
            // 将输入流保存为文件
            try (InputStream is = response.body()) {
                Files.copy(is, savePath, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("文件已保存至: " + savePath.toAbsolutePath());
            }
        } else {
            throw new RuntimeException("文件下载失败，状态码: " + response.statusCode());
        }
    }
}
