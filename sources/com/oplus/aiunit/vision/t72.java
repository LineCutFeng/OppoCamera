package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurVM.kt */
/* loaded from: classes10.dex */
public final class t72 {

    /* renamed from: a  reason: collision with root package name */
    public final float f10235a;
    public final float b;
    public final float c;
    public final float d;
    public final RectF e;

    public t72(float f, float f2, float f3, float f4, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "imageRect");
        this.f10235a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = rectF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t72)) {
            return false;
        }
        t72 t72 = (t72) obj;
        if (Float.compare(this.f10235a, t72.f10235a) == 0 && Float.compare(this.b, t72.b) == 0 && Float.compare(this.c, t72.c) == 0 && Float.compare(this.d, t72.d) == 0 && Intrinsics.areEqual(this.e, t72.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f10235a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlurParams(radius=");
        sb.append(this.f10235a);
        sb.append(", centerX=");
        sb.append(this.b);
        sb.append(", centerY=");
        sb.append(this.c);
        sb.append(", angle=");
        sb.append(this.d);
        sb.append(", imageRect=");
        return ou8.a(sb, this.e, ')');
    }
}
