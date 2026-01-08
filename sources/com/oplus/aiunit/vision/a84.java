package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageDetailsMenuBoundsViewModel.kt */
/* loaded from: classes8.dex */
public final class a84 {

    /* renamed from: a  reason: collision with root package name */
    public final List<oj1> f1824a;
    public final int b;

    public a84(List<oj1> list, int i) {
        Intrinsics.checkNotNullParameter(list, "colorList");
        this.f1824a = list;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a84)) {
            return false;
        }
        a84 a84 = (a84) obj;
        if (Intrinsics.areEqual(this.f1824a, a84.f1824a) && this.b == a84.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f1824a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackgroundColorData(colorList=");
        sb.append(this.f1824a);
        sb.append(", selectColor=");
        return kj1.a(sb, this.b, ')');
    }
}
