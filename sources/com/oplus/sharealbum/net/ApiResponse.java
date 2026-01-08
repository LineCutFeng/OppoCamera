package com.oplus.sharealbum.net;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.hsd;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ApiResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u001f*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0004\u001a\u00020\u0003H\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001b\u001a\u00020\u00188FX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/oplus/sharealbum/net/ApiResponse;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/io/Serializable;", "", "toString", "", "code", "I", "getCode", "()I", "setCode", "(I)V", "errMsg", "Ljava/lang/String;", "getErrMsg", "()Ljava/lang/String;", "setErrMsg", "(Ljava/lang/String;)V", "data", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "", "isSuccess$delegate", "Lkotlin/Lazy;", "isSuccess", "()Z", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ApiResponse<T> implements Serializable {
    public static final a Companion = new a();
    private static final long serialVersionUID = 1;
    @SerializedName("code")
    private int code;
    @SerializedName("data")
    private T data;
    @SerializedName("errmsg")
    private String errMsg;
    private final Lazy isSuccess$delegate = LazyKt.lazy(new b(this));

    /* compiled from: ApiResponse.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    /* compiled from: ApiResponse.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ApiResponse<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ApiResponse<T> apiResponse) {
            super(0);
            this.this$0 = apiResponse;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.getCode() == 100000);
        }
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final boolean isSuccess() {
        return ((Boolean) this.isSuccess$delegate.getValue()).booleanValue();
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(T t) {
        this.data = t;
    }

    public final void setErrMsg(String str) {
        this.errMsg = str;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("ApiResponse(code=");
        sb.append(this.code);
        sb.append(", errMsg=");
        sb.append(this.errMsg);
        sb.append(", data=");
        return hsd.a(sb, this.data, ')');
    }
}
