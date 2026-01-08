package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public final class mth {

    /* renamed from: a  reason: collision with root package name */
    public final j3a<Matrix> f7328a;
    public final j3a<Pose> b;
    public final j3a<Matrix> c;
    public final j3a<Pose> d;
    public final j3a<RectF> e;
    public iy0 f;
    public final j3a<RectF> g;
    public final RectF h;
    public final RectF i;
    public final RectF j;

    public mth(j3a<Matrix> j3a, j3a<Pose> j3a2, j3a<Matrix> j3a3, j3a<Pose> j3a4, j3a<RectF> j3a5, iy0 iy0, j3a<RectF> j3a6, RectF rectF, RectF rectF2, RectF rectF3) {
        Intrinsics.checkNotNullParameter(j3a, "contentTransform");
        Intrinsics.checkNotNullParameter(j3a2, "contentPose");
        Intrinsics.checkNotNullParameter(j3a3, "fullTransform");
        Intrinsics.checkNotNullParameter(j3a4, "fullPose");
        Intrinsics.checkNotNullParameter(j3a5, "contentDrawingOutBound");
        Intrinsics.checkNotNullParameter(iy0, "animationState");
        Intrinsics.checkNotNullParameter(j3a6, "clipRect");
        Intrinsics.checkNotNullParameter(rectF, "imageRect");
        Intrinsics.checkNotNullParameter(rectF2, "previewArea");
        Intrinsics.checkNotNullParameter(rectF3, "fullContentVisibleRect");
        this.f7328a = j3a;
        this.b = j3a2;
        this.c = j3a3;
        this.d = j3a4;
        this.e = j3a5;
        this.f = iy0;
        this.g = j3a6;
        this.h = rectF;
        this.i = rectF2;
        this.j = rectF3;
    }

    public final int a() {
        return (int) this.h.height();
    }

    public final int b() {
        return (int) this.h.width();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mth)) {
            return false;
        }
        mth mth = (mth) obj;
        if (Intrinsics.areEqual(this.f7328a, mth.f7328a) && Intrinsics.areEqual(this.b, mth.b) && Intrinsics.areEqual(this.c, mth.c) && Intrinsics.areEqual(this.d, mth.d) && Intrinsics.areEqual(this.e, mth.e) && Intrinsics.areEqual(this.f, mth.f) && Intrinsics.areEqual(this.g, mth.g) && Intrinsics.areEqual(this.h, mth.h) && Intrinsics.areEqual(this.i, mth.i) && Intrinsics.areEqual(this.j, mth.j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        int hashCode4 = this.e.hashCode();
        int hashCode5 = this.f.hashCode();
        int hashCode6 = this.g.hashCode();
        int hashCode7 = this.h.hashCode();
        int hashCode8 = this.i.hashCode();
        return this.j.hashCode() + ((hashCode8 + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f7328a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreviewAnimationProperties(contentTransform=");
        sb.append(this.f7328a);
        sb.append(", contentPose=");
        sb.append(this.b);
        sb.append(", fullTransform=");
        sb.append(this.c);
        sb.append(", fullPose=");
        sb.append(this.d);
        sb.append(", contentDrawingOutBound=");
        sb.append(this.e);
        sb.append(", animationState=");
        sb.append(this.f);
        sb.append(", clipRect=");
        sb.append(this.g);
        sb.append(", imageRect=");
        sb.append(this.h);
        sb.append(", previewArea=");
        sb.append(this.i);
        sb.append(", fullContentVisibleRect=");
        return ou8.a(sb, this.j, ')');
    }
}
