package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkOperationRecord.kt */
/* loaded from: classes10.dex */
public final class tyn {

    /* renamed from: a  reason: collision with root package name */
    public final j5m f10584a;
    public final jsn b;
    public final OperationType c;

    public tyn(j5m j5m, jsn jsn, OperationType operationType) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        this.f10584a = j5m;
        this.b = jsn;
        this.c = operationType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tyn)) {
            return false;
        }
        tyn tyn = (tyn) obj;
        if (Intrinsics.areEqual(this.f10584a, tyn.f10584a) && Intrinsics.areEqual(this.b, tyn.b) && this.c == tyn.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        j5m j5m = this.f10584a;
        if (j5m == null) {
            i = 0;
        } else {
            i = j5m.hashCode();
        }
        int i3 = i * 31;
        jsn jsn = this.b;
        if (jsn != null) {
            i2 = jsn.hashCode();
        }
        return this.c.hashCode() + ((i3 + i2) * 31);
    }

    public final String toString() {
        return "WatermarkRecorderEntry(thumbnailInfo=" + this.f10584a + ", watermarkInfo=" + this.b + ", operationType=" + this.c + ')';
    }
}
