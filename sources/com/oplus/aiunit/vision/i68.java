package com.oplus.aiunit.vision;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class i68 {

    /* renamed from: a  reason: collision with root package name */
    public final int f5369a;
    public final int b;
    public final boolean c;

    public i68(int i, int i2, boolean z) {
        this.f5369a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        i68 i68;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i68) && this.f5369a == (i68 = (i68) obj).f5369a && this.b == i68.b && this.c == i68.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f5369a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameInfo:{minFrame=");
        sb.append(this.f5369a);
        sb.append(",maxFrame=");
        sb.append(this.b);
        sb.append(",positive=");
        return lg2.c(sb, this.c, '}');
    }
}
