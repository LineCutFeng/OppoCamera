package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes4.dex */
public class HttpResponseData<T> {
    @SerializedName("code")
    private int mCode;
    @SerializedName("data")
    private T mData;
    @SerializedName("message")
    private String mMessage;

    public int getCode() {
        return this.mCode;
    }

    public T getData() {
        return this.mData;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public void setCode(int i) {
        this.mCode = i;
    }

    public void setData(T t) {
        this.mData = t;
    }

    public void setMessage(String str) {
        this.mMessage = str;
    }
}
