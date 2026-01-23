package com.ruoyi.cw.minimax.resp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class T2AResponse {
    @JsonProperty("task_id")
    private Long taskId;

    @JsonProperty("task_token")
    private String taskToken;

    @JsonProperty("file_id")
    private Long fileId;

    @JsonProperty("usage_characters")
    private Integer usageCharacters;

    @JsonProperty("base_resp")
    private BaseResp baseResp;

    // 内部类BaseResp
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class BaseResp {
        @JsonProperty("status_code")
        private Integer statusCode;

        @JsonProperty("status_msg")
        private String statusMsg;
    }

}
