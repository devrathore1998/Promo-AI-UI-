package com.api.f2;

import com.google.gson.annotations.SerializedName;

public class F2Response {
    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private Object data;

    @SerializedName("executionTime")
    private long executionTime;

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public Object getData() { return data; }
    public long getExecutionTime() { return executionTime; }

    public boolean isSuccess() {
        return "SUCCESS".equalsIgnoreCase(status);
    }
}
