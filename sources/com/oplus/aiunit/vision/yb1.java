package com.oplus.aiunit.vision;

/* compiled from: AvInfo.kt */
/* loaded from: classes10.dex */
public final class yb1 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12479a;
    public final int b;
    public final int c;

    public yb1(int i, int i2, int i3) {
        this.f12479a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        yb1 yb1;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof yb1) && this.f12479a == (yb1 = (yb1) obj).f12479a && this.b == yb1.b && this.c == yb1.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f12479a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioInfo(audioStreamCount=");
        sb.append(this.f12479a);
        sb.append(", audioSampleRate=");
        sb.append(this.b);
        sb.append(", audioChannelCount=");
        return kj1.a(sb, this.c, ')');
    }
}
