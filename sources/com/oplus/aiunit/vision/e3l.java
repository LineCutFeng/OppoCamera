package com.oplus.aiunit.vision;

/* compiled from: ISpecStrategy.kt */
/* loaded from: classes11.dex */
public final class e3l {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3529a;
    public final boolean b;

    public e3l() {
        this(true, true);
    }

    public final boolean equals(Object obj) {
        e3l e3l;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e3l) && this.f3529a == (e3l = (e3l) obj).f3529a && this.b == e3l.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f3529a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpecOptions(reduceResolution=");
        sb.append(this.f3529a);
        sb.append(", reduceFps=");
        return lg2.c(sb, this.b, ')');
    }

    public e3l(boolean z, boolean z2) {
        this.f3529a = z;
        this.b = z2;
    }
}
