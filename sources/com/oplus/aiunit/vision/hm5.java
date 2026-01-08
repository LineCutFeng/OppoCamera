package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class hm5 {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f5135a;
    public final boolean b;

    public hm5(RectF rectF, boolean z) {
        Intrinsics.checkNotNullParameter(rectF, "displayRect");
        this.f5135a = rectF;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm5)) {
            return false;
        }
        hm5 hm5 = (hm5) obj;
        if (Intrinsics.areEqual(this.f5135a, hm5.f5135a) && this.b == hm5.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f5135a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayRectWrapper(displayRect=");
        sb.append(this.f5135a);
        sb.append(", withAnimation=");
        return lg2.c(sb, this.b, ')');
    }
}
