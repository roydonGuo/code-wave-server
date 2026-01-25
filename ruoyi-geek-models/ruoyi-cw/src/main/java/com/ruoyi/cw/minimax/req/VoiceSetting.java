package com.ruoyi.cw.minimax.req;

import lombok.Data;

@Data
public class VoiceSetting {
    private String voiceId = "audiobook_male_1"; // 默认声音ID
    private int speed = 1;
    private int vol = 1;
    private int pitch = 1;

}
