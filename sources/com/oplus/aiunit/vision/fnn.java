package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelineAccessibilityTouchHelper.kt */
/* loaded from: classes8.dex */
public final class fnn {

    /* renamed from: a  reason: collision with root package name */
    public final int f4218a;
    public final int b;
    public final int c;
    public final String d;
    public String e;
    public final Rect f;
    public final List<Integer> g;

    public fnn() {
        throw null;
    }

    public fnn(int i, int i2, int i3, String str) {
        Rect rect = new Rect();
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(str, "elementType");
        Intrinsics.checkNotNullParameter("", "description");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(arrayList, "actions");
        this.f4218a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = "";
        this.f = rect;
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        fnn fnn;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fnn) && this.f4218a == (fnn = (fnn) obj).f4218a && this.b == fnn.b && this.c == fnn.c && Intrinsics.areEqual(this.d, fnn.d) && Intrinsics.areEqual(this.e, fnn.e) && Intrinsics.areEqual(this.f, fnn.f) && Intrinsics.areEqual(this.g, fnn.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.g.hashCode() + vm2.a(this.f, nl.b(this.e, nl.b(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f4218a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VirtualItem(id=");
        sb.append(this.f4218a);
        sb.append(", nodeIndex=");
        sb.append(this.b);
        sb.append(", itemIndex=");
        sb.append(this.c);
        sb.append(", elementType=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", rect=");
        sb.append(this.f);
        sb.append(", actions=");
        return irl.a(sb, this.g, ')');
    }
}
