package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public final class qc3 implements j3a<RectF> {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f8909a;
    public final RectF b;
    public final RectF c;

    public qc3(RectF rectF, RectF rectF2, RectF rectF3) {
        Intrinsics.checkNotNullParameter(rectF, "current");
        Intrinsics.checkNotNullParameter(rectF2, "final");
        Intrinsics.checkNotNullParameter(rectF3, "default");
        this.f8909a = rectF;
        this.b = rectF2;
        this.c = rectF3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final RectF a() {
        return this.b;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final RectF b() {
        return this.f8909a;
    }

    @Override // com.oplus.aiunit.vision.j3a
    public final boolean c() {
        RectF rectF = this.b;
        float f = rectF.left;
        RectF rectF2 = this.c;
        if (Math.abs(f - rectF2.left) > 0.1f || Math.abs(rectF.top - rectF2.top) > 0.1f || Math.abs(rectF.right - rectF2.right) > 0.1f || Math.abs(rectF.bottom - rectF2.bottom) > 0.1f) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc3)) {
            return false;
        }
        qc3 qc3 = (qc3) obj;
        if (Intrinsics.areEqual(this.f8909a, qc3.f8909a) && Intrinsics.areEqual(this.b, qc3.b) && Intrinsics.areEqual(this.c, qc3.c)) {
            return true;
        }
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.j3a
    public final RectF getDefault() {
        return this.c;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f8909a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClipRectProperty(current=");
        sb.append(this.f8909a);
        sb.append(", final=");
        sb.append(this.b);
        sb.append(", default=");
        return ou8.a(sb, this.c, ')');
    }
}
