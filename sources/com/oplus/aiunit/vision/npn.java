package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class npn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f7710a;
    public final String b;

    public npn() {
        this(false, "");
    }

    public final boolean equals(Object obj) {
        npn npn;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof npn) && this.f7710a == (npn = (npn) obj).f7710a && Intrinsics.areEqual(this.b, npn.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Boolean.hashCode(this.f7710a) * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkColorInfo(isUseBlackBackground=");
        sb.append(this.f7710a);
        sb.append(", colors=");
        return q15.a(sb, this.b, ')');
    }

    public npn(boolean z, String str) {
        this.f7710a = z;
        this.b = str;
    }
}
