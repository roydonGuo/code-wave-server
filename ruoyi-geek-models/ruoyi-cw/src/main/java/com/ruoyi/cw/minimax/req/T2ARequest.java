package com.ruoyi.cw.minimax.req;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class T2ARequest {
    private String model;
    private String text;
    private VoiceSetting voiceSetting;
    private AudioSetting audioSetting;
    private PronunciationDict pronunciationDict;
    private String languageBoost;
    private VoiceModify voiceModify;
    private String textFileId;

    // 构造函数、getter和setter方法
    public T2ARequest(String text) {
        this.text = text;
        this.model = "speech-2.8-hd"; // 默认模型
        this.languageBoost = "auto"; // 默认
        this.voiceSetting = new VoiceSetting();
        this.audioSetting = new AudioSetting();
        this.voiceModify = new VoiceModify();
    }

}
