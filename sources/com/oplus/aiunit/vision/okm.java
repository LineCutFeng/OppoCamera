package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TouchEventSource.kt */
/* loaded from: classes8.dex */
public interface okm {

    /* compiled from: TouchEventSource.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(MotionEvent motionEvent);

        void b(MotionEvent motionEvent);

        void c(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);

        void d(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);

        void e(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6);

        void f(MotionEvent motionEvent, float f, float f2);

        void g();

        void h(MotionEvent motionEvent, float f, float f2);

        void onDoubleTap(MotionEvent motionEvent);

        void onDoubleTapEvent(MotionEvent motionEvent);

        void onDown(MotionEvent motionEvent);

        void onLongPress(MotionEvent motionEvent);

        void onShowPress(MotionEvent motionEvent);

        void onSingleTapConfirmed(MotionEvent motionEvent);

        void onSingleTapUp(MotionEvent motionEvent);
    }

    /* compiled from: TouchEventSource.kt */
    /* loaded from: classes8.dex */
    public static class b implements a {
        @Override // com.oplus.aiunit.vision.okm.a
        public final void onDoubleTapEvent(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        }

        @Override // com.oplus.aiunit.vision.okm.a
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        }

        @Override // com.oplus.aiunit.vision.okm.a
        public final void onSingleTapConfirmed(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        }
    }

    void a(boolean z);

    void b(tsm tsm);

    void c();

    void d(tsm tsm);
}
