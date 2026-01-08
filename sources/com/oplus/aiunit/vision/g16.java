package com.oplus.aiunit.vision;

/* compiled from: VideoEdgeEffect.kt */
/* loaded from: classes10.dex */
public final class g16 {

    /* renamed from: a  reason: collision with root package name */
    public final float f4366a;
    public final boolean b;

    public g16(float f, boolean z) {
        this.f4366a = f;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g16)) {
            return false;
        }
        g16 g16 = (g16) obj;
        if (Float.compare(this.f4366a, g16.f4366a) == 0 && this.b == g16.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Float.hashCode(this.f4366a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EdgeEffectInfo(scalePercent=");
        sb.append(this.f4366a);
        sb.append(", isVideoEdgeEnable=");
        return lg2.c(sb, this.b, ')');
    }
}
