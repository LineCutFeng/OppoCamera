package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatMenuType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageFloatMenuItem.kt */
/* loaded from: classes8.dex */
public final class oa4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7957a;
    public final int b;
    public final CollageFloatMenuType c;
    public final qa4 d;

    public oa4(int i, int i2, CollageFloatMenuType collageFloatMenuType, qa4 qa4) {
        Intrinsics.checkNotNullParameter(collageFloatMenuType, "menuType");
        Intrinsics.checkNotNullParameter(qa4, "itemState");
        this.f7957a = i;
        this.b = i2;
        this.c = collageFloatMenuType;
        this.d = qa4;
    }

    public final boolean equals(Object obj) {
        oa4 oa4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof oa4) && this.f7957a == (oa4 = (oa4) obj).f7957a && this.b == oa4.b && this.c == oa4.c && Intrinsics.areEqual(this.d, oa4.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.b, Integer.hashCode(this.f7957a) * 31, 31);
        return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "CollageFloatMenuItem(iconRes=" + this.f7957a + ", titleRes=" + this.b + ", menuType=" + this.c + ", itemState=" + this.d + ')';
    }

    public /* synthetic */ oa4(int i, int i2, CollageFloatMenuType collageFloatMenuType) {
        this(i, i2, collageFloatMenuType, new qa4(false, false, null, null, 31));
    }
}
