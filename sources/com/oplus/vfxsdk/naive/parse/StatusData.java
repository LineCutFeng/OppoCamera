package com.oplus.vfxsdk.naive.parse;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COERenderer.kt */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0001HÆ\u0003J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/oplus/vfxsdk/naive/parse/StatusData;", "", "value", "anim", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getAnim", "()Ljava/lang/Object;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StatusData {
    private final Object anim;
    private final Object value;

    public StatusData(Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "value");
        Intrinsics.checkNotNullParameter(obj2, "anim");
        this.value = obj;
        this.anim = obj2;
    }

    public static /* synthetic */ StatusData copy$default(StatusData statusData, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = statusData.value;
        }
        if ((i & 2) != 0) {
            obj2 = statusData.anim;
        }
        return statusData.copy(obj, obj2);
    }

    public final Object component1() {
        return this.value;
    }

    public final Object component2() {
        return this.anim;
    }

    public final StatusData copy(Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "value");
        Intrinsics.checkNotNullParameter(obj2, "anim");
        return new StatusData(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusData)) {
            return false;
        }
        StatusData statusData = (StatusData) obj;
        if (Intrinsics.areEqual(this.value, statusData.value) && Intrinsics.areEqual(this.anim, statusData.anim)) {
            return true;
        }
        return false;
    }

    public final Object getAnim() {
        return this.anim;
    }

    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.anim.hashCode() + (this.value.hashCode() * 31);
    }

    public String toString() {
        Object obj = this.value;
        Object obj2 = this.anim;
        return "StatusData(value=" + obj + ", anim=" + obj2 + ")";
    }
}
