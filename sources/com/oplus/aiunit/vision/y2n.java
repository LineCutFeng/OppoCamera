package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.basebiz.util.screen.ScreenType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutStyleUtils.kt */
/* loaded from: classes8.dex */
public final class y2n {

    /* renamed from: a  reason: collision with root package name */
    public final int f12383a;
    public final int b;
    public final int c;
    public final int d;
    public final Rect e;
    public final Rect f;
    public final Rect g;
    public final ScreenType h;
    public float i;

    public y2n(int i, int i2, int i3, int i4, Rect rect, Rect rect2, Rect rect3, ScreenType screenType) {
        Intrinsics.checkNotNullParameter(rect, "itemRect");
        Intrinsics.checkNotNullParameter(rect2, "titleRect");
        Intrinsics.checkNotNullParameter(rect3, "mediaRect");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        this.f12383a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = rect;
        this.f = rect2;
        this.g = rect3;
        this.h = screenType;
    }

    public final boolean equals(Object obj) {
        y2n y2n;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y2n) && this.f12383a == (y2n = (y2n) obj).f12383a && this.b == y2n.b && this.c == y2n.c && this.d == y2n.d && Intrinsics.areEqual(this.e, y2n.e) && Intrinsics.areEqual(this.f, y2n.f) && Intrinsics.areEqual(this.g, y2n.g) && this.h == y2n.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode() + vm2.a(this.g, vm2.a(this.f, vm2.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f12383a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "UIInfo(columnCount=" + this.f12383a + ", recyclerViewPadding=" + this.b + ", itemWidth=" + this.c + ", radius=" + this.d + ", itemRect=" + this.e + ", titleRect=" + this.f + ", mediaRect=" + this.g + ", screenType=" + this.h + ')';
    }
}
