package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GestureCollector.kt */
@SourceDebugExtension({"SMAP\nGestureCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureCollector.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/GestureCollector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"})
/* loaded from: classes9.dex */
public final class dy8 implements l9e, View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final jy8 f3474a;
    public boolean c;
    public ey8 i;
    public final int j;
    public float k;
    public float l;
    public boolean m;
    public float b = 1.0f;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public final boolean g = true;
    public boolean h = true;

    public dy8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3474a = new jy8(context, this);
        this.j = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        float f7;
        boolean z = this.e;
        if (!z) {
            return false;
        }
        if (!z) {
            f6 = 1.0f;
        }
        if (z) {
            f7 = f6 / this.b;
        } else {
            f7 = 0.0f;
        }
        this.b = f6;
        ey8 ey8 = this.i;
        if (ey8 == null) {
            return false;
        }
        ey8.h(f, f2, f7);
        return true;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean g() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        boolean z = this.e;
        if (!z) {
            return false;
        }
        if (!z) {
            f6 = 1.0f;
        }
        this.b = f6;
        ey8 ey8 = this.i;
        if (ey8 != null) {
            return ey8.g();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.kdj.b
    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
        ey8 ey8;
        Intrinsics.checkNotNullParameter(kdj, "detector");
        if (this.e && (ey8 = this.i) != null) {
            return ey8.f();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        Boolean bool;
        if (this.c) {
            ey8 ey8 = this.i;
            if (ey8 != null) {
                ey8.e();
            }
            this.c = false;
        }
        if (motionEvent == null) {
            return false;
        }
        ey8 ey82 = this.i;
        if (ey82 != null) {
            ey82.a(motionEvent);
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.f0a.a
    public final boolean o() {
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        if (!this.h) {
            return false;
        }
        ey8 ey8 = this.i;
        if (ey8 != null) {
            ey8.onDoubleTap();
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        ey8 ey8 = this.i;
        if (ey8 != null) {
            return ey8.onDown(motionEvent);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        if (this.g) {
            this.c = true;
            ey8 ey8 = this.i;
            if (ey8 != null) {
                ey8.d(motionEvent);
            }
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ey8 ey8;
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        if (!this.f || (ey8 = this.i) == null) {
            return true;
        }
        ey8.c(f, f2);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        ey8 ey8 = this.i;
        if (ey8 != null) {
            return ey8.onSingleTapConfirmed(motionEvent);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        ey8 ey8 = this.i;
        if (ey8 != null) {
            return ey8.onSingleTapUp(motionEvent);
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.m = true;
            this.k = motionEvent.getX();
            this.l = motionEvent.getY();
        } else if (action == 2) {
            float abs = Math.abs(motionEvent.getX() - this.k);
            float abs2 = Math.abs(motionEvent.getY() - this.l);
            if (this.m) {
                int i = this.j;
                if (abs > ((float) i) || abs2 > ((float) i)) {
                    this.m = false;
                    ey8 ey8 = this.i;
                    if (ey8 != null) {
                        ey8.b(motionEvent);
                    }
                }
            }
        }
        if (this.d) {
            return this.f3474a.a(motionEvent);
        }
        return false;
    }
}
