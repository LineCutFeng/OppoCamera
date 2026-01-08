package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.zw0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class qth implements ey8 {

    /* renamed from: a  reason: collision with root package name */
    public final mx0 f9160a;
    public final View b;
    public View c;
    public final PointF d = new PointF();

    public qth(mx0 mx0, View view) {
        Intrinsics.checkNotNullParameter(mx0, "rawAnimCtrl");
        Intrinsics.checkNotNullParameter(view, "contentView");
        this.f9160a = mx0;
        this.b = view;
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final void a(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        this.f9160a.v();
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final boolean b(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final void c(float f, float f2) {
        mx0 mx0 = this.f9160a;
        ax0 ax0 = mx0.g;
        ax0.getClass();
        ax0.b(zw0.c.h);
        mx0.n(f, f2);
        mx0.e();
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final boolean d(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final boolean f() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final boolean g() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final void h(float f, float f2, float f3) {
        View view = this.c;
        if (view != null) {
            PointF pointF = this.d;
            ThreadLocal<int[]> threadLocal = tln.f10410a;
            Intrinsics.checkNotNullParameter(view, "sourceView");
            View view2 = this.b;
            Intrinsics.checkNotNullParameter(view2, "targetView");
            Intrinsics.checkNotNullParameter(pointF, "outPoint");
            int[] iArr = tln.f10410a.get();
            Intrinsics.checkNotNull(iArr);
            int[] iArr2 = iArr;
            int[] iArr3 = tln.b.get();
            Intrinsics.checkNotNull(iArr3);
            int[] iArr4 = iArr3;
            view.getLocationOnScreen(iArr2);
            view2.getLocationOnScreen(iArr4);
            float f4 = (((float) iArr2[0]) + f) - ((float) iArr4[0]);
            pointF.x = f4;
            float f5 = (((float) iArr2[1]) + f2) - ((float) iArr4[1]);
            pointF.y = f5;
            mx0 mx0 = this.f9160a;
            mx0.m(f3, f4, f5);
            mx0.e();
        }
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final void e() {
    }

    @Override // com.oplus.aiunit.vision.ey8
    public final void onDoubleTap() {
    }
}
