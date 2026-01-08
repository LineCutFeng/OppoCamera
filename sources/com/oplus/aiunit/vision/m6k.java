package com.oplus.aiunit.vision;

/* compiled from: ShareConfig.kt */
/* loaded from: classes8.dex */
public final class m6k {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7063a;
    public boolean b;
    public boolean c;
    public boolean d;

    public m6k() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6k)) {
            return false;
        }
        m6k m6k = (m6k) obj;
        if (this.f7063a == m6k.f7063a && this.b == m6k.b && this.c == m6k.c && this.d == m6k.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f7063a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareConfig(isEraseLocation=");
        sb.append(this.f7063a);
        sb.append(", isEraseShotInfo=");
        sb.append(this.b);
        sb.append(", isImageConvertFormat=");
        sb.append(this.c);
        sb.append(", isVideoConvertFormat=");
        return lg2.c(sb, this.d, ')');
    }

    public m6k(int i) {
        this.f7063a = false;
        this.b = false;
        this.c = false;
        this.d = false;
    }
}
