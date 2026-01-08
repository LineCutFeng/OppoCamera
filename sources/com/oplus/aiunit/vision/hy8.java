package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.ldj;
import com.oplus.aiunit.vision.r8d;
import com.oplus.aiunit.vision.s5n;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GestureRecognizer.kt */
/* loaded from: classes8.dex */
public final class hy8 implements s5n.a, r8d.a, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ldj.a {

    /* renamed from: a  reason: collision with root package name */
    public final s5n f5266a;
    public final r8d b;
    public final ldj c;
    public final GestureDetector d;
    public fy8 e = new a();

    /* compiled from: GestureRecognizer.kt */
    /* loaded from: classes8.dex */
    public static final class a implements fy8 {
        @Override // com.oplus.aiunit.vision.fy8
        public final boolean a(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean b(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean c(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
            Intrinsics.checkNotNullParameter(ldj, "detector");
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean d(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
            Intrinsics.checkNotNullParameter(ldj, "detector");
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean e(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
            Intrinsics.checkNotNullParameter(ldj, "detector");
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return false;
        }

        @Override // com.oplus.aiunit.vision.fy8
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            return false;
        }
    }

    public hy8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5266a = new s5n(context, this);
        this.b = new r8d(context, this);
        this.c = new ldj(context, this);
        GestureDetector gestureDetector = new GestureDetector(context, this);
        gestureDetector.setOnDoubleTapListener(this);
        this.d = gestureDetector;
    }

    @Override // com.oplus.aiunit.vision.s5n.a
    public final boolean a(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.e.a(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.r8d.a
    public final boolean b(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.e.b(motionEvent);
    }

    @Override // com.oplus.aiunit.vision.ldj.a
    public final boolean c(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(ldj, "detector");
        return this.e.c(f, f2, f3, ldj, f4, f5, f6);
    }

    @Override // com.oplus.aiunit.vision.ldj.a
    public final boolean d(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(ldj, "detector");
        return this.e.d(f, f2, f3, ldj, f4, f5, f6);
    }

    @Override // com.oplus.aiunit.vision.ldj.a
    public final boolean e(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(ldj, "detector");
        return this.e.e(f, f2, f3, ldj, f4, f5, f6);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x014f A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(android.view.MotionEvent r18) {
        /*
        // Method dump skipped, instructions count: 348
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hy8.f(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.e.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.e.onDoubleTapEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.e.onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        return this.e.onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        this.e.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        return this.e.onScroll(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        this.e.onShowPress(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.e.onSingleTapConfirmed(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.e.onSingleTapUp(motionEvent);
    }
}
