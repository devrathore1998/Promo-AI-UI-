package com.api.qsmanager;

import com.google.gson.annotations.SerializedName;

public class QSManagerResponse {
    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("key")
    private String key;

    @SerializedName("value")
    private String value;

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public String getKey() { return key; }
    public String getValue() { return value; }

    public boolean isSuccess() {
        return "SUCCESS".equalsIgnoreCase(status);
    }
}
