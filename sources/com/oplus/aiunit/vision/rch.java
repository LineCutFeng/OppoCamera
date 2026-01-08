package com.oplus.aiunit.vision;

/* compiled from: PresentationPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class rch {

    /* renamed from: a  reason: collision with root package name */
    public final int f9371a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final double f;
    public final boolean g;
    public final boolean h;

    public rch() {
        this(0, false, false, false, 0, 0.0d, true, false);
    }

    public final boolean equals(Object obj) {
        rch rch;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rch) && this.f9371a == (rch = (rch) obj).f9371a && this.b == rch.b && this.c == rch.c && this.d == rch.d && this.e == rch.e && Double.compare(this.f, rch.f) == 0 && this.g == rch.g && this.h == rch.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + rd5.a(this.g, k3f.a(this.f, u8b.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Integer.hashCode(this.f9371a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackInfo(playerToken=");
        sb.append(this.f9371a);
        sb.append(", isMuted=");
        sb.append(this.b);
        sb.append(", isPlaying=");
        sb.append(this.c);
        sb.append(", isSeeking=");
        sb.append(this.d);
        sb.append(", duration=");
        sb.append(this.e);
        sb.append(", positionInPercent=");
        sb.append(this.f);
        sb.append(", isAudioValid=");
        sb.append(this.g);
        sb.append(", isHDRVideo=");
        return lg2.c(sb, this.h, ')');
    }

    public rch(int i, boolean z, boolean z2, boolean z3, long j, double d, boolean z4, boolean z5) {
        this.f9371a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = j;
        this.f = d;
        this.g = z4;
        this.h = z5;
    }
}
