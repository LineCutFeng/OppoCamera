package com.oplus.dmp.sdk.common.exception;

/* loaded from: classes5.dex */
public class BaseException extends RuntimeException {
    public int mErrorCode;
    public int mLevel;
    public String mMessage;

    public BaseException(String str, int i, int i2) {
        super(str);
        this.mMessage = str;
        this.mErrorCode = i;
        this.mLevel = i2;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public int getLevel() {
        return this.mLevel;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str = this.mMessage;
        if (str == null) {
            return super.getMessage();
        }
        return str;
    }

    @Override // java.lang.Throwable, java.lang.Object
    public String toString() {
        return "message:" + getMessage() + "; errorCode:" + this.mErrorCode + "; level:" + this.mLevel;
    }

    public BaseException(String str, Exception exc, int i, int i2) {
        super(str, exc);
        this.mMessage = str;
        this.mErrorCode = i;
        this.mLevel = i2;
    }

    public BaseException(Exception exc, int i, int i2) {
        super(exc);
        this.mErrorCode = i;
        this.mLevel = i2;
    }
}
