package com.platform.usercenter.account.ams.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.hsd;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

@Keep
/* loaded from: classes4.dex */
public class AcOauthApiResponse<T> {
    private int code;
    private T data;
    private String msg;

    public AcOauthApiResponse(int i, String str, T t) {
        this.code = i;
        this.msg = str;
        this.data = t;
    }

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isSuccess() {
        if (this.code == ResponseEnum.SUCCESS.getCode()) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{code=");
        sb.append(this.code);
        sb.append(", msg='");
        sb.append(this.msg);
        sb.append("', data=");
        return hsd.a(sb, this.data, '}');
    }
}
