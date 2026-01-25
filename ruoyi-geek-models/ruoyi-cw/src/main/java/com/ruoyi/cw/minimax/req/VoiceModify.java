package com.ruoyi.cw.minimax.req;

import lombok.Data;

@Data
public class VoiceModify {
    private int pitch = 0;
    private int intensity = 0;
    private int timbre = 0;
    private String soundEffects = "spacious_echo";

}
