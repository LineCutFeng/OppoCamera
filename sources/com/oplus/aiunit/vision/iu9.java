package com.oplus.aiunit.vision;

/* loaded from: classes11.dex */
public class iu9 {
    private int code;
    private String errorMsg;
    private String sessionId;

    public int getCode() {
        return this.code;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Header{sessionId='");
        sb.append(this.sessionId);
        sb.append("', code=");
        sb.append(this.code);
        sb.append(", errorMsg='");
        return vdo.a(sb, this.errorMsg, "'}");
    }
}
