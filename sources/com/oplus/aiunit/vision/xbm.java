package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelineGestureDetector.kt */
/* loaded from: classes8.dex */
public final class xbm {

    /* renamed from: a  reason: collision with root package name */
    public GestureDetector.OnGestureListener f12044a;
    public TimelineView b;
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public boolean h;
    public final GestureDetector i;

    /* compiled from: TimelineGestureDetector.kt */
    /* loaded from: classes8.dex */
    public static final class a implements GestureDetector.OnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xbm f12045a;

        public a(xbm xbm) {
            this.f12045a = xbm;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            GestureDetector.OnGestureListener onGestureListener = this.f12045a.f12044a;
            if (onGestureListener != null) {
                return onGestureListener.onDown(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            GestureDetector.OnGestureListener onGestureListener = this.f12045a.f12044a;
            if (onGestureListener != null) {
                return onGestureListener.onFling(motionEvent, motionEvent2, f, f2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            GestureDetector.OnGestureListener onGestureListener = this.f12045a.f12044a;
            if (onGestureListener != null) {
                onGestureListener.onLongPress(motionEvent);
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            xbm xbm = this.f12045a;
            xbm.g = true;
            GestureDetector.OnGestureListener onGestureListener = xbm.f12044a;
            if (onGestureListener != null) {
                return onGestureListener.onScroll(motionEvent, motionEvent2, f, f2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            GestureDetector.OnGestureListener onGestureListener = this.f12045a.f12044a;
            if (onGestureListener != null) {
                onGestureListener.onShowPress(motionEvent);
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            GestureDetector.OnGestureListener onGestureListener = this.f12045a.f12044a;
            if (onGestureListener != null) {
                return onGestureListener.onSingleTapUp(motionEvent);
            }
            return false;
        }
    }

    public xbm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new GestureDetector(context.getApplicationContext(), new a(this));
    }
}
