package com.oplus.aiunit.vision;

import android.view.MotionEvent;

/* compiled from: GestureListener.kt */
/* loaded from: classes8.dex */
public interface fy8 {
    boolean a(MotionEvent motionEvent);

    boolean b(MotionEvent motionEvent);

    boolean c(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);

    boolean d(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);

    boolean e(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);

    boolean onDoubleTap(MotionEvent motionEvent);

    boolean onDoubleTapEvent(MotionEvent motionEvent);

    boolean onDown(MotionEvent motionEvent);

    boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    void onLongPress(MotionEvent motionEvent);

    boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

    void onShowPress(MotionEvent motionEvent);

    boolean onSingleTapConfirmed(MotionEvent motionEvent);

    boolean onSingleTapUp(MotionEvent motionEvent);
}
