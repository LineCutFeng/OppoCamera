package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IExportVideoEngine.kt */
/* loaded from: classes9.dex */
public final class ok7 {

    /* renamed from: a  reason: collision with root package name */
    public final long f8093a;
    public final int b;
    public final int c;
    public final String d;
    public final Long e;
    public final float f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public ok7(long j, int i, int i2, String str, Long l, float f, boolean z, boolean z2, boolean z3, int i3) {
        boolean z4;
        str = (i3 & 8) != 0 ? null : str;
        l = (i3 & 16) != 0 ? null : l;
        f = (i3 & 32) != 0 ? 0.0f : f;
        if ((i3 & 64) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        z = (i3 & 128) != 0 ? false : z;
        z2 = (i3 & 256) != 0 ? false : z2;
        z3 = (i3 & 512) != 0 ? false : z3;
        this.f8093a = j;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = l;
        this.f = f;
        this.g = z4;
        this.h = z;
        this.i = z2;
        this.j = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ok7)) {
            return false;
        }
        ok7 ok7 = (ok7) obj;
        if (this.f8093a == ok7.f8093a && this.b == ok7.b && this.c == ok7.c && Intrinsics.areEqual(this.d, ok7.d) && Intrinsics.areEqual(this.e, ok7.e) && Float.compare(this.f, ok7.f) == 0 && this.g == ok7.g && this.h == ok7.h && this.i == ok7.i && this.j == ok7.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.c, l65.a(this.b, Long.hashCode(this.f8093a) * 31, 31), 31);
        int i2 = 0;
        String str = this.d;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Long l = this.e;
        if (l != null) {
            i2 = l.hashCode();
        }
        return Boolean.hashCode(this.j) + rd5.a(this.i, rd5.a(this.h, rd5.a(this.g, ym4.a(this.f, (i3 + i2) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExportVideoOptions(dateTaken=");
        sb.append(this.f8093a);
        sb.append(", videoWidth=");
        sb.append(this.b);
        sb.append(", videoHeight=");
        sb.append(this.c);
        sb.append(", eisData=");
        sb.append(this.d);
        sb.append(", customBitrate=");
        sb.append(this.e);
        sb.append(", fps=");
        sb.append(this.f);
        sb.append(", isSupportTranscodeToHigher=");
        sb.append(this.g);
        sb.append(", requiresHdrCompatibilityCheck=");
        sb.append(this.h);
        sb.append(", enableDecoderInNoRealtimeMode=");
        sb.append(this.i);
        sb.append(", shouldPreserveColorSpace=");
        return lg2.c(sb, this.j, ')');
    }
}
