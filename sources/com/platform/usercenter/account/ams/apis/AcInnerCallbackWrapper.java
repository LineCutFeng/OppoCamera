package com.platform.usercenter.account.ams.apis;

import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcInnerCallbackWrapper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcInnerCallbackWrapper;", "", "traceId", "", Constants.METHOD_CALLBACK, "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "(Ljava/lang/String;Lcom/platform/usercenter/account/ams/apis/AcCallback;)V", "getCallback", "()Lcom/platform/usercenter/account/ams/apis/AcCallback;", "getTraceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcInnerCallbackWrapper {
    private final AcCallback<Object> callback;
    private final String traceId;

    public AcInnerCallbackWrapper(String str, AcCallback<Object> acCallback) {
        Intrinsics.checkNotNullParameter(str, "traceId");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        this.traceId = str;
        this.callback = acCallback;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcInnerCallbackWrapper copy$default(AcInnerCallbackWrapper acInnerCallbackWrapper, String str, AcCallback acCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acInnerCallbackWrapper.traceId;
        }
        if ((i & 2) != 0) {
            acCallback = acInnerCallbackWrapper.callback;
        }
        return acInnerCallbackWrapper.copy(str, acCallback);
    }

    public final String component1() {
        return this.traceId;
    }

    public final AcCallback<Object> component2() {
        return this.callback;
    }

    public final AcInnerCallbackWrapper copy(String str, AcCallback<Object> acCallback) {
        Intrinsics.checkNotNullParameter(str, "traceId");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        return new AcInnerCallbackWrapper(str, acCallback);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AcInnerCallbackWrapper)) {
            return false;
        }
        AcInnerCallbackWrapper acInnerCallbackWrapper = (AcInnerCallbackWrapper) obj;
        if (Intrinsics.areEqual(this.traceId, acInnerCallbackWrapper.traceId) && Intrinsics.areEqual(this.callback, acInnerCallbackWrapper.callback)) {
            return true;
        }
        return false;
    }

    public final AcCallback<Object> getCallback() {
        return this.callback;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        return this.callback.hashCode() + (this.traceId.hashCode() * 31);
    }

    public String toString() {
        return "AcInnerCallbackWrapper(traceId=" + this.traceId + ", callback=" + this.callback + ')';
    }
}
