package com.oplus.sharealbum.bean;

import androidx.annotation.Keep;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CommonGalleryResponse.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0017\u0018\u0000 \u001c*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00158FX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/oplus/sharealbum/bean/CommonGalleryResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "code", "I", "getCode", "()I", "setCode", "(I)V", "", "errMsg", "Ljava/lang/String;", "getErrMsg", "()Ljava/lang/String;", "setErrMsg", "(Ljava/lang/String;)V", "data", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "", "isSuccess$delegate", "Lkotlin/Lazy;", "isSuccess", "()Z", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public class CommonGalleryResponse<T> {
    private static final int CODE_OK = 200;
    public static final a Companion = new a();
    private final T data;
    private int code = -1;
    private String errMsg = "";
    private final Lazy isSuccess$delegate = LazyKt.lazy(new b(this));

    /* compiled from: CommonGalleryResponse.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    /* compiled from: CommonGalleryResponse.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ CommonGalleryResponse<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CommonGalleryResponse<T> commonGalleryResponse) {
            super(0);
            this.this$0 = commonGalleryResponse;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.getCode() == 200);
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

    public final void setErrMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errMsg = str;
    }
}
