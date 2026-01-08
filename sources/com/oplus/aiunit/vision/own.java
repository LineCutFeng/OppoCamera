package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class own {

    /* renamed from: a  reason: collision with root package name */
    public final jsn f8260a;
    public final Bitmap b;

    public own(Bitmap bitmap, jsn jsn) {
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        this.f8260a = jsn;
        this.b = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof own)) {
            return false;
        }
        own own = (own) obj;
        if (Intrinsics.areEqual(this.f8260a, own.f8260a) && Intrinsics.areEqual(this.b, own.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f8260a.hashCode() * 31;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkParams(watermarkInfo=");
        sb.append(this.f8260a);
        sb.append(", watermarkCapture=");
        return lg2.b(sb, this.b, ')');
    }
}
