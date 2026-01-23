package com.ruoyi.cw.minimax;

import com.ruoyi.cw.minimax.req.AudioSetting;
import com.ruoyi.cw.minimax.req.PronunciationDict;
import com.ruoyi.cw.minimax.req.T2ARequest;
import com.ruoyi.cw.minimax.req.VoiceSetting;
import com.ruoyi.cw.minimax.resp.T2AResponse;

import java.util.ArrayList;

public class MiniMaxT2AExample {

    // 文本转语音异步任务
    // 1、先传文本创建任务

    // 2、根据任务id获取结果

    public static void main(String[] args) {
        // 1. 替换为你的API密钥（在MiniMax平台获取）
        String apiKey = "sk-api--xu230xyusVU03nu049_VQtNp6hBYdybsdfyZTQ1cgzL-9CNmeZgj8iNiE290TS6INZd6TM3ST0dJhKYhtCtLHaTYkOYDJxa31dzYeaHIauksUBHM6REJUM";

        // 2. 创建客户端
        MiniMaxT2AClient client = new MiniMaxT2AClient(apiKey);

        // 3. 构建请求
        T2ARequest request = new T2ARequest("真正的危险不是计算机开始像人一样思考。");

        // 3.1 设置模型（可选）
        request.setTextFileId("358720481866161");

        // 3.2 配置声音（可选）
//        VoiceSetting voiceSetting = new VoiceSetting();
//        voiceSetting.setVoiceId("male-qn-qingse");
//        voiceSetting.setSpeed(1.1f); // 加快语速
//        request.setVoiceSetting(voiceSetting);

        // 3.3 配置音频输出（可选）
//        AudioSetting audioSetting = new AudioSetting();
//        audioSetting.setFormat("wav"); // 改为wav格式
//        audioSetting.setAudioSampleRate(44100); // CD音质
//        request.setAudioSetting(audioSetting);

        PronunciationDict pronunciationDict = new PronunciationDict();
        ArrayList<String> strings = new ArrayList<>();
        strings.add("危险/dangerous");
        pronunciationDict.setTone(strings);
        request.setPronunciationDict(pronunciationDict);

        try {
            // 4. 发送请求创建任务
            System.out.println("正在创建语音合成任务...");
            T2AResponse response = client.createSpeechTask(request);

            // 5. 检查响应
            if (response.getBaseResp().getStatusCode() == 0) {
                System.out.println("任务创建成功!");
                System.out.println("任务ID: " + response.getTaskId());
                System.out.println("文件ID: " + response.getFileId());
                System.out.println("计费字符数: " + response.getUsageCharacters());

                // 6. 下载音频文件（需等待任务完成，实际使用中可能需要轮询任务状态）
                // MiniMaxFileDownloader downloader = new MiniMaxFileDownloader(apiKey);
                // downloader.downloadFile(response.getFileId().toString(), Path.of("output.mp3"));
            } else {
                System.err.println("任务创建失败: " + response.getBaseResp().getStatusMsg());
            }
        } catch (Exception e) {
            System.err.println("请求过程中出现异常: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
