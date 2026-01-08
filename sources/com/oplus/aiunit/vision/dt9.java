package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: LaunchExitPopupTrackHelper.kt */
/* loaded from: classes9.dex */
public final class dt9 {

    /* renamed from: a  reason: collision with root package name */
    public String f3407a;
    public long b;
    public String c;
    public final long d;

    public dt9() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dt9)) {
            return false;
        }
        dt9 dt9 = (dt9) obj;
        if (Intrinsics.areEqual(this.f3407a, dt9.f3407a) && this.b == dt9.b && Intrinsics.areEqual(this.c, dt9.c) && this.d == dt9.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + nl.b(this.c, u8b.a(this.b, this.f3407a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HdrTrackInfo(transcodingStatus=");
        sb.append(this.f3407a);
        sb.append(", number=");
        sb.append(this.b);
        sb.append(", durationStatus=");
        sb.append(this.c);
        sb.append(", costTime=");
        return mu7.a(sb, this.d, ')');
    }

    public dt9(int i) {
        Intrinsics.checkNotNullParameter("0", "transcodingStatus");
        Intrinsics.checkNotNullParameter("", "durationStatus");
        this.f3407a = "0";
        this.b = 0;
        this.c = "";
        this.d = 0;
    }
}
