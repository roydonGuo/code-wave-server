package com.ruoyi.cw.minimax.req;

import lombok.Data;

@Data
public class VoiceSetting {
    private String voiceId = "audiobook_male_1"; // 默认声音ID
    private Float speed = 1.0f;
    private Float vol = 1.0f;
    private Float pitch = 1.0f;

}
