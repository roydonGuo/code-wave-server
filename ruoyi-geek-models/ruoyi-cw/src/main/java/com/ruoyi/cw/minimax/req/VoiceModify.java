package com.ruoyi.cw.minimax.req;

import lombok.Data;

@Data
public class VoiceModify {
    private Float pitch = 0f;
    private Float intensity = 0f;
    private Float timbre = 0f;
    private String soundEffects = "spacious_echo";

}
