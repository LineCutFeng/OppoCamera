package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GestureRecognizer.kt */
/* loaded from: classes9.dex */
public final class kn4 implements jn4 {

    /* renamed from: a  reason: collision with root package name */
    public final jn4 f6389a;

    public kn4(jn4 jn4) {
        Intrinsics.checkNotNullParameter(jn4, "delegateListener");
        this.f6389a = jn4;
    }

    @Override // com.oplus.aiunit.vision.u5n.a
    public final boolean a(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.f6389a.a(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.g0a.a
    public final boolean b(float f, float f2) {
        return this.f6389a.b(f, f2);
    }

    @Override // com.oplus.aiunit.vision.ndj.e
    public final boolean c(float f, float f2, float f3, float f4, float f5, float f6, ndj ndj) {
        Intrinsics.checkNotNullParameter(ndj, "detector");
        return this.f6389a.c(f, f2, f3, f4, f5, f6, ndj);
    }

    @Override // com.oplus.aiunit.vision.ndj.e
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, ndj ndj) {
        Intrinsics.checkNotNullParameter(ndj, "detector");
        return this.f6389a.d(f, f2, f3, f4, f5, f6, ndj);
    }

    @Override // com.oplus.aiunit.vision.ndj.e
    public final boolean e(float f, float f2, float f3, float f4, float f5, float f6, ndj ndj) {
        Intrinsics.checkNotNullParameter(ndj, "detector");
        return this.f6389a.e(f, f2, f3, f4, f5, f6, ndj);
    }

    @Override // com.oplus.aiunit.vision.g0a.a
    public final boolean f(float f, float f2) {
        return this.f6389a.f(f, f2);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.f6389a.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.f6389a.onDoubleTapEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.f6389a.onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        return this.f6389a.onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        this.f6389a.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        return this.f6389a.onScroll(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        this.f6389a.onShowPress(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.f6389a.onSingleTapConfirmed(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.f6389a.onSingleTapUp(motionEvent);
    }
}
