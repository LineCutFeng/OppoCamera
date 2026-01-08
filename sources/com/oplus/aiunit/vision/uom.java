package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIBestTakeUtils.kt */
/* loaded from: classes10.dex */
public final class uom {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f10916a;
    public final Rect b;
    public final float c;

    public uom(float f, Rect rect, Rect rect2) {
        Intrinsics.checkNotNullParameter(rect, "faceRect");
        Intrinsics.checkNotNullParameter(rect2, "imageAreaVisible");
        this.f10916a = rect;
        this.b = rect2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uom)) {
            return false;
        }
        uom uom = (uom) obj;
        if (Intrinsics.areEqual(this.f10916a, uom.f10916a) && Intrinsics.areEqual(this.b, uom.b) && Float.compare(this.c, uom.c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + vm2.a(this.b, this.f10916a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransferredRectInfoBasedOnPreviewArea(faceRect=");
        sb.append(this.f10916a);
        sb.append(", imageAreaVisible=");
        sb.append(this.b);
        sb.append(", scale=");
        return tue.b(sb, this.c, ')');
    }
}
