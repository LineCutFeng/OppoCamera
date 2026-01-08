package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class qpn {

    /* renamed from: a  reason: collision with root package name */
    public final String f9105a;

    public qpn() {
        this("");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qpn) && Intrinsics.areEqual(this.f9105a, ((qpn) obj).f9105a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f9105a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("WatermarkCustomInfo(info="), this.f9105a, ')');
    }

    public qpn(String str) {
        this.f9105a = str;
    }
}
