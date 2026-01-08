package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSData.kt */
/* loaded from: classes9.dex */
public final class tkb {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f10391a;
    public final prb b;
    public final opb c;
    public final Rect d;
    public final Rect e;
    public final int f;
    public final osb g;
    public final WeakReference<Activity> h;

    public tkb() {
        throw null;
    }

    public tkb(Matrix matrix, prb prb, opb opb, Rect rect, int i, osb osb, WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(matrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(opb, "lnSDetectResult");
        Intrinsics.checkNotNullParameter(rect, "imageBoundingBoxOnScreen");
        Intrinsics.checkNotNullParameter(osb, "lnsTapLocation");
        Intrinsics.checkNotNullParameter(weakReference, "activityRef");
        this.f10391a = matrix;
        this.b = prb;
        this.c = opb;
        this.d = rect;
        this.e = null;
        this.f = i;
        this.g = osb;
        this.h = weakReference;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tkb)) {
            return false;
        }
        tkb tkb = (tkb) obj;
        if (Intrinsics.areEqual(this.f10391a, tkb.f10391a) && Intrinsics.areEqual(this.b, tkb.b) && Intrinsics.areEqual(this.c, tkb.c) && Intrinsics.areEqual(this.d, tkb.d) && Intrinsics.areEqual(this.e, tkb.e) && this.f == tkb.f && Intrinsics.areEqual(this.g, tkb.g) && Intrinsics.areEqual(this.h, tkb.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f10391a.hashCode() * 31;
        int i2 = 0;
        prb prb = this.b;
        if (prb == null) {
            i = 0;
        } else {
            i = prb.hashCode();
        }
        int a2 = vm2.a(this.d, (this.c.hashCode() + ((hashCode + i) * 31)) * 31, 31);
        Rect rect = this.e;
        if (rect != null) {
            i2 = rect.hashCode();
        }
        return this.h.hashCode() + ((this.g.hashCode() + l65.a(this.f, (a2 + i2) * 31, 31)) * 31);
    }

    public final String toString() {
        return "LaunchParams(imageMatrix=" + this.f10391a + ", hitSubjectItem=" + this.b + ", lnSDetectResult=" + this.c + ", imageBoundingBoxOnScreen=" + this.d + ", windowBound=" + this.e + ", maxNumberOfPixels=" + this.f + ", lnsTapLocation=" + this.g + ", activityRef=" + this.h + ')';
    }
}
