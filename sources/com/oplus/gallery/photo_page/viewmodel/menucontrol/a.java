package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import android.graphics.Rect;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.vm2;
import com.oplus.aiunit.vision.ywc;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuDefinition.kt */
/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f14621a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final ywc f;
    public final e g;
    public final Rect h;
    public final boolean j;
    public boolean i = false;
    public twc k = null;

    public a(int i, boolean z, boolean z2, boolean z3, boolean z4, ywc ywc, e eVar, Rect rect, boolean z5) {
        Intrinsics.checkNotNullParameter(ywc, "menuIcon");
        Intrinsics.checkNotNullParameter(eVar, "tips");
        Intrinsics.checkNotNullParameter(rect, "extraTouchArea");
        this.f14621a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = ywc;
        this.g = eVar;
        this.h = rect;
        this.j = z5;
    }

    public final e a() {
        if (this.c) {
            return this.g;
        }
        return e.b.f14623a;
    }

    public final boolean equals(Object obj) {
        a aVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && this.f14621a == (aVar = (a) obj).f14621a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g) && Intrinsics.areEqual(this.h, aVar.h) && this.i == aVar.i && this.j == aVar.j && Intrinsics.areEqual(this.k, aVar.k)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Integer.hashCode(this.f14621a) * 31, 31), 31), 31), 31);
        int hashCode = this.g.hashCode();
        int a3 = rd5.a(this.j, rd5.a(this.i, vm2.a(this.h, (hashCode + ((this.f.hashCode() + a2) * 31)) * 31, 31), 31), 31);
        twc twc = this.k;
        if (twc == null) {
            i = 0;
        } else {
            i = twc.hashCode();
        }
        return a3 + i;
    }

    public final String toString() {
        return "MenuItemState(id=" + this.f14621a + ", isVisible=" + this.b + ", isEnabled=" + this.c + ", isCheckable=" + this.d + ", isChecked=" + this.e + ", menuIcon=" + this.f + ", tips=" + this.g + ", extraTouchArea=" + this.h + ", isLongPressed=" + this.i + ", isGrayDisplay=" + this.j + ", iconTheme=" + this.k + ')';
    }
}
