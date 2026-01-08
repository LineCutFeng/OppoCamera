package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class eb3 {

    /* renamed from: a  reason: collision with root package name */
    public final wn7 f3611a;
    public final RectF b;
    public final Size c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final RectF g;

    public eb3(wn7 wn7, RectF rectF, Size size, boolean z, boolean z2, RectF rectF2, RectF rectF3) {
        Intrinsics.checkNotNullParameter(wn7, "selectedFrame");
        Intrinsics.checkNotNullParameter(size, "size");
        this.f3611a = wn7;
        this.b = rectF;
        this.c = size;
        this.d = z;
        this.e = z2;
        this.f = rectF2;
        this.g = rectF3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb3)) {
            return false;
        }
        eb3 eb3 = (eb3) obj;
        if (Intrinsics.areEqual(this.f3611a, eb3.f3611a) && Intrinsics.areEqual(this.b, eb3.b) && Intrinsics.areEqual(this.c, eb3.c) && this.d == eb3.d && this.e == eb3.e && Intrinsics.areEqual(this.f, eb3.f) && Intrinsics.areEqual(this.g, eb3.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f3611a.hashCode() * 31;
        int i3 = 0;
        RectF rectF = this.b;
        if (rectF == null) {
            i = 0;
        } else {
            i = rectF.hashCode();
        }
        int a2 = rd5.a(this.e, rd5.a(this.d, (this.c.hashCode() + ((hashCode + i) * 31)) * 31, 31), 31);
        RectF rectF2 = this.f;
        if (rectF2 == null) {
            i2 = 0;
        } else {
            i2 = rectF2.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        RectF rectF3 = this.g;
        if (rectF3 != null) {
            i3 = rectF3.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChoosePopViewInitInfo(selectedFrame=");
        sb.append(this.f3611a);
        sb.append(", currentBoundRectF=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", isLandScape=");
        sb.append(this.d);
        sb.append(", isSmallScreen=");
        sb.append(this.e);
        sb.append(", previewRect=");
        sb.append(this.f);
        sb.append(", fullContentVisibleArea=");
        return ou8.a(sb, this.g, ')');
    }
}
