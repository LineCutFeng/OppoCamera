package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class zrn {

    /* renamed from: a  reason: collision with root package name */
    public final String f13113a;

    public zrn() {
        this("");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zrn) && Intrinsics.areEqual(this.f13113a, ((zrn) obj).f13113a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f13113a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return q15.a(new StringBuilder("WatermarkFilterInfo(info="), this.f13113a, ')');
    }

    public zrn(String str) {
        this.f13113a = str;
    }
}
