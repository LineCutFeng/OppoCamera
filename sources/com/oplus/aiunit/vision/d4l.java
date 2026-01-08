package com.oplus.aiunit.vision;

/* compiled from: ISelfSplitter.kt */
/* loaded from: classes9.dex */
public final class d4l {
    public static final d4l d = new d4l(false, false, false);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3116a;
    public final boolean b;
    public final boolean c;

    public d4l(boolean z, boolean z2, boolean z3) {
        this.f3116a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        d4l d4l;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d4l) && this.f3116a == (d4l = (d4l) obj).f3116a && this.b == d4l.b && this.c == d4l.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rd5.a(this.b, Boolean.hashCode(this.f3116a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SplitOperationUsability(allowMoveToSplittingPage=");
        sb.append(this.f3116a);
        sb.append(", allowSplitAsNewInstance=");
        sb.append(this.b);
        sb.append(", allowFullScreen=");
        return lg2.c(sb, this.c, ')');
    }
}
