package com.oplus.aiunit.vision;

/* compiled from: VideoThumbnailDecoderUtils.kt */
/* loaded from: classes10.dex */
public final class wn9 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11780a;
    public final boolean b;
    public final boolean c;

    public wn9() {
        this(false, false, false);
    }

    public final boolean equals(Object obj) {
        wn9 wn9;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wn9) && this.f11780a == (wn9 = (wn9) obj).f11780a && this.b == wn9.b && this.c == wn9.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rd5.a(this.b, Boolean.hashCode(this.f11780a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HardwareDecoderConfig(isSupportDolby=");
        sb.append(this.f11780a);
        sb.append(", isSupportDolbyGPU=");
        sb.append(this.b);
        sb.append(", isSupportDolbyGPUWithP010=");
        return lg2.c(sb, this.c, ')');
    }

    public wn9(boolean z, boolean z2, boolean z3) {
        this.f11780a = z;
        this.b = z2;
        this.c = z3;
    }
}
