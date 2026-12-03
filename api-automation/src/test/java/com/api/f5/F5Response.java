package com.api.f5;

import com.google.gson.annotations.SerializedName;

public class F5Response {
    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private Object data;

    @SerializedName("runId")
    private String runId;

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public Object getData() { return data; }
    public String getRunId() { return runId; }

    public boolean isSuccess() {
        return "SUCCESS".equalsIgnoreCase(status);
    }
}
