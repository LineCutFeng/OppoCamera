package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterPhotoInfo.kt */
/* loaded from: classes10.dex */
public final class zy4 {

    /* renamed from: a  reason: collision with root package name */
    public float f13184a;
    public RectF b;

    public zy4() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy4)) {
            return false;
        }
        zy4 zy4 = (zy4) obj;
        if (Float.compare(this.f13184a, zy4.f13184a) == 0 && Intrinsics.areEqual(this.b, zy4.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Float.hashCode(this.f13184a) * 31;
        RectF rectF = this.b;
        if (rectF == null) {
            i = 0;
        } else {
            i = rectF.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CropRegion(version=");
        sb.append(this.f13184a);
        sb.append(", clipRectF=");
        return ou8.a(sb, this.b, ')');
    }

    public zy4(int i) {
        this.f13184a = 0.0f;
        this.b = null;
    }
}
