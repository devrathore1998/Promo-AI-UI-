package com.api.nationalwisecigs;

import com.google.gson.annotations.SerializedName;

public class NationalWiseCigsResponse {
    @SerializedName("status")
    private String status;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private Object data;

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public Object getData() { return data; }

    public boolean isSuccess() {
        return "SUCCESS".equalsIgnoreCase(status);
    }
}
