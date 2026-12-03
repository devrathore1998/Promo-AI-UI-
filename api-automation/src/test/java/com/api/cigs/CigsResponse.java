package com.api.cigs;

import com.google.gson.annotations.SerializedName;

public class CigsResponse {
    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private Object data;

    @SerializedName("recordCount")
    private int recordCount;

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public Object getData() { return data; }
    public int getRecordCount() { return recordCount; }

    public boolean isSuccess() {
        return "SUCCESS".equalsIgnoreCase(status);
    }
}
