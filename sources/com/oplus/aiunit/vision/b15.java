package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomMenu.kt */
/* loaded from: classes5.dex */
public final class b15 {

    /* renamed from: a  reason: collision with root package name */
    public final int f2176a;
    public final int b;
    public final int c = 9;
    public final c15 d;

    public b15(int i, int i2, uvm uvm) {
        Intrinsics.checkNotNullParameter(uvm, "menuClickListener");
        this.f2176a = i;
        this.b = i2;
        this.d = uvm;
    }

    public final boolean equals(Object obj) {
        b15 b15;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b15) && this.f2176a == (b15 = (b15) obj).f2176a && this.b == b15.b && this.c == b15.c && Intrinsics.areEqual(this.d, b15.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f2176a) * 31, 31), 31);
    }

    public final String toString() {
        return "CustomMenu(menuId=" + this.f2176a + ", menuTextRes=" + this.b + ", menuOrder=" + this.c + ", menuClickListener=" + this.d + ')';
    }
}
