package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuDefinition.kt */
/* loaded from: classes8.dex */
public final class qxc {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9204a;
    public final boolean b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Map<Integer, a> f;

    public qxc() {
        this(0, 0, false, null, 63);
    }

    public final boolean equals(Object obj) {
        qxc qxc;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qxc) && this.f9204a == (qxc = (qxc) obj).f9204a && this.b == qxc.b && this.c == qxc.c && this.d == qxc.d && this.e == qxc.e && Intrinsics.areEqual(this.f, qxc.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + rd5.a(this.e, l65.a(this.d, l65.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f9204a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuState(isTopMenuVisible=");
        sb.append(this.f9204a);
        sb.append(", isBottomMenuVisible=");
        sb.append(this.b);
        sb.append(", topMenuResId=");
        sb.append(this.c);
        sb.append(", bottomMenuResId=");
        sb.append(this.d);
        sb.append(", isMenuItemDataValid=");
        sb.append(this.e);
        sb.append(", menuItemStates=");
        return q15.b(sb, this.f, ')');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    public qxc(int i, int i2, boolean z, LinkedHashMap linkedHashMap, int i3) {
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        z = (i3 & 16) != 0 ? false : z;
        LinkedHashMap emptyMap = (i3 & 32) != 0 ? MapsKt.emptyMap() : linkedHashMap;
        Intrinsics.checkNotNullParameter(emptyMap, "menuItemStates");
        this.f9204a = false;
        this.b = false;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = emptyMap;
    }
}
