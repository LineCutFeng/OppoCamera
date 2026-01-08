package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetectItem.kt */
/* loaded from: classes9.dex */
public final class hg5 {

    /* renamed from: a  reason: collision with root package name */
    public final qlc f5049a;
    public final List<Integer> b;
    public final Bitmap c;

    public hg5(qlc qlc, List<Integer> list, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        this.f5049a = qlc;
        this.b = list;
        this.c = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hg5)) {
            return false;
        }
        hg5 hg5 = (hg5) obj;
        if (Intrinsics.areEqual(this.f5049a, hg5.f5049a) && Intrinsics.areEqual(this.b, hg5.b) && Intrinsics.areEqual(this.c, hg5.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f5049a.hashCode() * 31;
        int i2 = 0;
        List<Integer> list = this.b;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectItem(mediaItem=");
        sb.append(this.f5049a);
        sb.append(", labelIds=");
        sb.append(this.b);
        sb.append(", bitmap=");
        return lg2.b(sb, this.c, ')');
    }
}
