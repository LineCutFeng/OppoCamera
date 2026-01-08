package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.filter.FilterUIBeanId;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterUiBean.kt */
/* loaded from: classes10.dex */
public final class z08 {

    /* renamed from: a  reason: collision with root package name */
    public final FilterUIBeanId f12785a;
    public final int b;
    public final int c;

    public z08() {
        this(0);
    }

    public final boolean equals(Object obj) {
        z08 z08;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof z08) && this.f12785a == (z08 = (z08) obj).f12785a && this.b == z08.b && this.c == z08.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, this.f12785a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilterUIBean(id=");
        sb.append(this.f12785a);
        sb.append(", menuIndex=");
        sb.append(this.b);
        sb.append(", ruleScrollerIndex=");
        return kj1.a(sb, this.c, ')');
    }

    public z08(FilterUIBeanId filterUIBeanId, int i, int i2) {
        Intrinsics.checkNotNullParameter(filterUIBeanId, "id");
        this.f12785a = filterUIBeanId;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ z08(int i) {
        this(FilterUIBeanId.NONE, 0, 0);
    }
}
