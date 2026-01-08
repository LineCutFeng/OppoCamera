package com.oplus.aiunit.vision;

/* compiled from: SendOptionData.kt */
/* loaded from: classes8.dex */
public final class pwj {

    /* renamed from: a  reason: collision with root package name */
    public boolean f8723a;
    public boolean b;
    public boolean c;
    public boolean d;

    public pwj() {
        this(false, false, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pwj)) {
            return false;
        }
        pwj pwj = (pwj) obj;
        if (this.f8723a == pwj.f8723a && this.b == pwj.b && this.c == pwj.c && this.d == pwj.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f8723a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendOptionData(isHasLocation=");
        sb.append(this.f8723a);
        sb.append(", isHasShotInfo=");
        sb.append(this.b);
        sb.append(", isHasImageConvertFormat=");
        sb.append(this.c);
        sb.append(", isHasVideoConvertFormat=");
        return lg2.c(sb, this.d, ')');
    }

    public pwj(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f8723a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }
}
