package com.ruoyi.cw.minimax.req;

import lombok.Data;

@Data
public class AudioSetting {
    private Integer audioSampleRate = 32000;
    private Integer bitrate = 128000;
    private String format = "mp3";
    private Integer channel = 2;
}
