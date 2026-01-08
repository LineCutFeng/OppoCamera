package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.framework.abilities.caching.ResultCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheResult.kt */
/* loaded from: classes9.dex */
public final class bv2 {

    /* renamed from: a  reason: collision with root package name */
    public final ResultCode f2537a;
    public final lu2 b;

    public bv2(ResultCode resultCode, lu2 lu2) {
        Intrinsics.checkNotNullParameter(resultCode, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
        this.f2537a = resultCode;
        this.b = lu2;
    }

    public final boolean a() {
        return this.f2537a.isSuccess();
    }

    public final boolean equals(Object obj) {
        bv2 bv2;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof bv2) && this.f2537a == (bv2 = (bv2) obj).f2537a && Intrinsics.areEqual(this.b, bv2.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f2537a.hashCode() * 31;
        lu2 lu2 = this.b;
        if (lu2 == null) {
            i = 0;
        } else {
            i = lu2.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "CacheResult(resultCode=" + this.f2537a + ", key=" + this.b + ')';
    }
}
