package com.oplus.aiunit.vision;

/* compiled from: ActivityMultiWindowAllowanceObserverWrapper.kt */
/* loaded from: classes9.dex */
public final class vt {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11406a;
    public final boolean b;
    public final boolean c;

    public vt() {
        this(false, false, false);
    }

    public final boolean equals(Object obj) {
        vt vtVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof vt) && this.f11406a == (vtVar = (vt) obj).f11406a && this.b == vtVar.b && this.c == vtVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rd5.a(this.b, Boolean.hashCode(this.f11406a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityMultiWindowAllowanceWrapper(allowSelfSplitToSplitScreen=");
        sb.append(this.f11406a);
        sb.append(", allowSwitchToFullScreen=");
        sb.append(this.b);
        sb.append(", allowSwitchToSplitScreen=");
        return lg2.c(sb, this.c, ')');
    }

    public /* synthetic */ vt(int i) {
        this(false, false, false);
    }

    public vt(boolean z, boolean z2, boolean z3) {
        this.f11406a = z;
        this.b = z2;
        this.c = z3;
    }
}
