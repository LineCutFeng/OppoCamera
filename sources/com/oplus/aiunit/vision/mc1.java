package com.oplus.aiunit.vision;

/* compiled from: AudioParameter.kt */
/* loaded from: classes8.dex */
public final class mc1 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7112a;
    public final int b;
    public final int c;

    public mc1() {
        this(44100, 16, 2);
    }

    public final boolean equals(Object obj) {
        mc1 mc1;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mc1) && this.f7112a == (mc1 = (mc1) obj).f7112a && this.b == mc1.b && this.c == mc1.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f7112a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioParameters(sampleRate=");
        sb.append(this.f7112a);
        sb.append(", bitDepth=");
        sb.append(this.b);
        sb.append(", channelLayout=");
        return cic.a(sb, this.c, ")");
    }

    public mc1(int i, int i2, int i3) {
        this.f7112a = i;
        this.b = i2;
        this.c = i3;
    }
}
