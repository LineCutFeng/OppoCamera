package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkTextContentWindow.kt */
/* loaded from: classes10.dex */
public final class dxc {
    public final int b;

    /* renamed from: a  reason: collision with root package name */
    public final Integer f3466a = null;
    public final boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public int f = 0;

    public dxc(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dxc)) {
            return false;
        }
        dxc dxc = (dxc) obj;
        if (Intrinsics.areEqual(this.f3466a, dxc.f3466a) && this.b == dxc.b && this.c == dxc.c && this.d == dxc.d && this.e == dxc.e && this.f == dxc.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Integer num = this.f3466a;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        return Integer.hashCode(this.f) + rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, l65.a(this.b, i * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuListPopupItem(drawableLeft=");
        sb.append(this.f3466a);
        sb.append(", titleId=");
        sb.append(this.b);
        sb.append(", isRedDotVisible=");
        sb.append(this.c);
        sb.append(", isEnabled=");
        sb.append(this.d);
        sb.append(", isChecked=");
        sb.append(this.e);
        sb.append(", groupId=");
        return kj1.a(sb, this.f, ')');
    }
}
