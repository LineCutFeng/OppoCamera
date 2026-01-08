package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEncoder.kt */
/* loaded from: classes8.dex */
public final class gin {
    public final h3b b;
    public final int c;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    /* renamed from: a  reason: collision with root package name */
    public final String f4599a = "video/hevc";
    public final int d = 1;

    public gin(h3b h3b, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter("video/hevc", "mimeType");
        Intrinsics.checkNotNullParameter(h3b, "exportResolution");
        this.b = h3b;
        this.c = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gin)) {
            return false;
        }
        gin gin = (gin) obj;
        if (Intrinsics.areEqual(this.f4599a, gin.f4599a) && Intrinsics.areEqual(this.b, gin.b) && this.c == gin.c && this.d == gin.d && this.e == gin.e && this.f == gin.f && this.g == gin.g && this.h == gin.h && this.i == gin.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Integer.hashCode(this.i) + l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, (hashCode + (this.f4599a.hashCode() * 31)) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoSpec(mimeType=");
        sb.append(this.f4599a);
        sb.append(", exportResolution=");
        sb.append(this.b);
        sb.append(", exportFrameRate=");
        sb.append(this.c);
        sb.append(", keyFrameInterval=");
        sb.append(this.d);
        sb.append(", bitRate=");
        sb.append(this.e);
        sb.append(", dataSpace=");
        sb.append(this.f);
        sb.append(", profile=");
        sb.append(this.g);
        sb.append(", level=");
        sb.append(this.h);
        sb.append(", rotate=");
        return cic.a(sb, this.i, ")");
    }
}
