package com.oplus.aiunit.vision;

import android.view.MotionEvent;

/* compiled from: GestureCollector.kt */
/* loaded from: classes9.dex */
public interface ey8 {
    void a(MotionEvent motionEvent);

    boolean b(MotionEvent motionEvent);

    void c(float f, float f2);

    boolean d(MotionEvent motionEvent);

    void e();

    boolean f();

    boolean g();

    void h(float f, float f2, float f3);

    void onDoubleTap();

    boolean onDown(MotionEvent motionEvent);

    boolean onSingleTapConfirmed(MotionEvent motionEvent);

    boolean onSingleTapUp(MotionEvent motionEvent);
}
