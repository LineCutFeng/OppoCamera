package com.platform.usercenter.common.net.newnet.data;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.platform.usercenter.common.util.AcJsonUtils;

@Keep
/* loaded from: classes4.dex */
public class AcIdSdkNetResponse<T, E> {
    private int code;
    private T data;
    private AcIdSdkErrorBean<E> error;
    private String netMessage;

    @Keep
    /* loaded from: classes4.dex */
    public static class AcIdSdkErrorBean<E> {
        private E errorData;
        private String message;

        public E getErrorData() {
            return this.errorData;
        }

        public String getMessage() {
            return this.message;
        }

        public void setErrorData(E e) {
            this.errorData = e;
        }

        public void setMessage(String str) {
            this.message = str;
        }

        private AcIdSdkErrorBean(String str, E e) {
            this.message = str;
            this.errorData = e;
        }
    }

    public AcIdSdkNetResponse(int i, AcIdSdkErrorBean<E> acIdSdkErrorBean, T t, String str) {
        this.code = i;
        this.error = acIdSdkErrorBean;
        this.data = t;
        this.netMessage = str;
    }

    public static <T, E> AcIdSdkNetResponse<T, E> createError(int i, String str, String str2) {
        return new AcIdSdkNetResponse<>(i, new AcIdSdkErrorBean(str, null), null, str2);
    }

    public static <T, E> AcIdSdkNetResponse<T, E> createSuccess(T t) {
        return new AcIdSdkNetResponse<>(200, new AcIdSdkErrorBean("", null), t, "");
    }

    public static boolean isNetWorkError(int i) {
        if (-417006 == i || -417005 == i || -417004 == i || -417003 == i || -417002 == i || -417001 == i) {
            return true;
        }
        return i > 200 && i < 1000;
    }

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public AcIdSdkErrorBean<E> getError() {
        return this.error;
    }

    public String getErrorMessage() {
        AcIdSdkErrorBean<E> acIdSdkErrorBean = this.error;
        if (acIdSdkErrorBean != null) {
            return ((AcIdSdkErrorBean) acIdSdkErrorBean).message;
        }
        return "";
    }

    public String getNetMessage() {
        return this.netMessage;
    }

    public boolean isSuccess() {
        if (this.code == 200) {
            return true;
        }
        return false;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(T t) {
        this.data = t;
    }

    public void setError(AcIdSdkErrorBean<E> acIdSdkErrorBean) {
        this.error = acIdSdkErrorBean;
    }

    public void setNetMessage(String str) {
        this.netMessage = str;
    }

    @NonNull
    public String toString() {
        return AcJsonUtils.toJson(this);
    }

    public boolean isNetWorkError() {
        return isNetWorkError(this.code);
    }
}
