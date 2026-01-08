package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoOptions.kt */
/* loaded from: classes11.dex */
public final class qgn {

    /* renamed from: a  reason: collision with root package name */
    public final String f8986a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ qgn(String str, boolean z, int i) {
        this(str, (i & 2) != 0 ? false : z, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qgn)) {
            return false;
        }
        qgn qgn = (qgn) obj;
        if (Intrinsics.areEqual(this.f8986a, qgn.f8986a) && this.b == qgn.b && this.c == qgn.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rd5.a(this.b, this.f8986a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoOptions(mimeType=");
        sb.append(this.f8986a);
        sb.append(", isEncoder=");
        sb.append(this.b);
        sb.append(", isDesireHardwareAccelerated=");
        return lg2.c(sb, this.c, ')');
    }

    public qgn(String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        this.f8986a = str;
        this.b = z;
        this.c = z2;
    }
}
