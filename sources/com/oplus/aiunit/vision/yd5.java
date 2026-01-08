package com.oplus.aiunit.vision;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.ud5;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailGestureDetector.kt */
/* loaded from: classes9.dex */
public final class yd5 extends Lambda implements Function0<ud5.a> {
    final /* synthetic */ ud5 this$0;

    /* compiled from: DetailGestureDetector.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<MotionEvent, Unit> {
        public a(Object obj) {
            super(1, obj, ud5.class, "onTouchEvent", "onTouchEvent(Landroid/view/MotionEvent;)Z", 8);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
            invoke(motionEvent);
            return Unit.INSTANCE;
        }

        public final void invoke(MotionEvent motionEvent) {
            float f;
            Intrinsics.checkNotNullParameter(motionEvent, "p0");
            ud5 ud5 = (ud5) this.receiver;
            ud5.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            if (bi8.Q()) {
                kg8.i("DetailGestureDetector", new xd5(motionEvent), 2);
            }
            if (ud5.f == null) {
                ud5.f = VelocityTracker.obtain();
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
            VelocityTracker velocityTracker = ud5.f;
            if (velocityTracker != null) {
                velocityTracker.addMovement(obtain);
            }
            obtain.recycle();
            float rawY = motionEvent.getRawY();
            int action = motionEvent.getAction();
            GestureDetector.OnGestureListener onGestureListener = ud5.f10762a;
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        VelocityTracker velocityTracker2 = ud5.f;
                        if (velocityTracker2 != null) {
                            velocityTracker2.computeCurrentVelocity(1000, ((Number) ud5.c.getValue()).floatValue());
                        }
                        onGestureListener.onScroll(ud5.d, motionEvent, 0.0f, ud5.e - rawY);
                        ud5.e = rawY;
                        return;
                    } else if (action != 3) {
                        return;
                    }
                }
                VelocityTracker velocityTracker3 = ud5.f;
                Lazy lazy = ud5.b;
                if (velocityTracker3 != null) {
                    f = velocityTracker3.getYVelocity();
                } else {
                    f = ((Number) lazy.getValue()).floatValue();
                }
                onGestureListener.onFling(ud5.d, motionEvent, ((Number) lazy.getValue()).floatValue(), f);
                VelocityTracker velocityTracker4 = ud5.f;
                if (velocityTracker4 != null) {
                    velocityTracker4.clear();
                }
                VelocityTracker velocityTracker5 = ud5.f;
                if (velocityTracker5 != null) {
                    velocityTracker5.recycle();
                }
                ud5.f = null;
                MotionEvent motionEvent2 = ud5.d;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                ud5.d = null;
                return;
            }
            ud5.e = rawY;
            MotionEvent motionEvent3 = ud5.d;
            if (motionEvent3 != null) {
                motionEvent3.recycle();
            }
            ud5.d = MotionEvent.obtain(motionEvent);
            onGestureListener.onDown(motionEvent);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yd5(ud5 ud5) {
        super(0);
        this.this$0 = ud5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ud5.a invoke() {
        return new ud5.a(new a(this.this$0));
    }
}
