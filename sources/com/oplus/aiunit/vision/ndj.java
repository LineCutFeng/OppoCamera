package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: ScaleRotateDetector.kt */
/* loaded from: classes9.dex */
public final class ndj implements gba {

    /* renamed from: a  reason: collision with root package name */
    public final e f7562a;
    public int d;
    public float e;
    public float f;
    public float g;
    public float h;
    public final boolean b = true;
    public final boolean c = true;
    public final PointF i = new PointF(Float.NaN, Float.NaN);
    public final PointF j = new PointF(Float.NaN, Float.NaN);
    public final PointF k = new PointF(Float.NaN, Float.NaN);

    /* compiled from: ScaleRotateDetector.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function7<Float, Float, Float, Float, Float, Float, ndj, Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(7);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function7
        public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, ndj ndj) {
            return invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue(), f5.floatValue(), f6.floatValue(), ndj);
        }

        public final Boolean invoke(float f, float f2, float f3, float f4, float f5, float f6, ndj ndj) {
            Intrinsics.checkNotNullParameter(ndj, "<anonymous parameter 6>");
            return Boolean.FALSE;
        }
    }

    /* compiled from: ScaleRotateDetector.kt */
    /* loaded from: classes9.dex */
    public interface e {
        boolean c(float f, float f2, float f3, float f4, float f5, float f6, ndj ndj);

        boolean d(float f, float f2, float f3, float f4, float f5, float f6, ndj ndj);

        boolean e(float f, float f2, float f3, float f4, float f5, float f6, ndj ndj);
    }

    public ndj(kn4 kn4) {
        Intrinsics.checkNotNullParameter(kn4, "onScaleRotateListener");
        this.f7562a = kn4;
    }

    public final void a() {
        PointF pointF = this.k;
        float f = pointF.x;
        PointF pointF2 = this.j;
        this.h = (float) Math.atan2((double) (pointF.y - pointF2.y), (double) (f - pointF2.x));
    }

    public final void b() {
        PointF pointF = this.k;
        float f = pointF.x;
        PointF pointF2 = this.j;
        float f2 = f - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        this.f = (float) Math.sqrt((double) ((f3 * f3) + (f2 * f2)));
    }

    public final boolean c(int i) {
        Function7 function7;
        float f;
        float f2;
        float f3;
        float f4;
        e eVar = this.f7562a;
        if (i == 1) {
            function7 = new Function7<Float, Float, Float, Float, Float, Float, ndj, Boolean>(eVar) { // from class: com.oplus.aiunit.vision.ndj.a
                public final Boolean invoke(float f5, float f6, float f7, float f8, float f9, float f10, ndj ndj) {
                    Intrinsics.checkNotNullParameter(ndj, "p6");
                    return Boolean.valueOf(((e) this.receiver).d(f5, f6, f7, f8, f9, f10, ndj));
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function7
                public /* bridge */ /* synthetic */ Boolean invoke(Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, ndj ndj) {
                    return invoke(f5.floatValue(), f6.floatValue(), f7.floatValue(), f8.floatValue(), f9.floatValue(), f10.floatValue(), ndj);
                }
            };
        } else if (i == 2) {
            function7 = new Function7<Float, Float, Float, Float, Float, Float, ndj, Boolean>(eVar) { // from class: com.oplus.aiunit.vision.ndj.b
                public final Boolean invoke(float f5, float f6, float f7, float f8, float f9, float f10, ndj ndj) {
                    Intrinsics.checkNotNullParameter(ndj, "p6");
                    return Boolean.valueOf(((e) this.receiver).c(f5, f6, f7, f8, f9, f10, ndj));
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function7
                public /* bridge */ /* synthetic */ Boolean invoke(Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, ndj ndj) {
                    return invoke(f5.floatValue(), f6.floatValue(), f7.floatValue(), f8.floatValue(), f9.floatValue(), f10.floatValue(), ndj);
                }
            };
        } else if (i != 3) {
            function7 = d.INSTANCE;
        } else {
            function7 = new Function7<Float, Float, Float, Float, Float, Float, ndj, Boolean>(eVar) { // from class: com.oplus.aiunit.vision.ndj.c
                public final Boolean invoke(float f5, float f6, float f7, float f8, float f9, float f10, ndj ndj) {
                    Intrinsics.checkNotNullParameter(ndj, "p6");
                    return Boolean.valueOf(((e) this.receiver).e(f5, f6, f7, f8, f9, f10, ndj));
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function7
                public /* bridge */ /* synthetic */ Boolean invoke(Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, ndj ndj) {
                    return invoke(f5.floatValue(), f6.floatValue(), f7.floatValue(), f8.floatValue(), f9.floatValue(), f10.floatValue(), ndj);
                }
            };
        }
        PointF pointF = this.i;
        PointF pointF2 = this.j;
        boolean z = this.c;
        if (z) {
            f = pointF.x;
        } else {
            f = pointF2.x;
        }
        if (z) {
            f2 = pointF.y;
        } else {
            f2 = pointF2.y;
        }
        boolean z2 = this.b;
        if (z2) {
            f3 = pointF.x;
        } else {
            f3 = pointF2.x;
        }
        if (z2) {
            f4 = pointF.y;
        } else {
            f4 = pointF2.y;
        }
        return ((Boolean) function7.invoke(Float.valueOf(RangesKt.coerceAtLeast(this.f / this.e, 0.01f)), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf((float) Math.toDegrees((double) (this.h - this.g))), Float.valueOf(f), Float.valueOf(f2), this)).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.gba
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        this.d = motionEvent.getPointerCount();
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        PointF pointF = this.j;
        PointF pointF2 = this.k;
        boolean z = true;
        if (action == 3) {
            n85.b("ScaleRotateDetector", new mdj(motionEvent));
        } else {
            PointF pointF3 = this.i;
            if (pointerCount == 1) {
                pointF.x = motionEvent.getX(0);
                pointF.y = motionEvent.getY(0);
                pointF2.x = Float.NaN;
                pointF2.y = Float.NaN;
                pointF3.x = pointF.x;
                pointF3.y = pointF.y;
            } else if (pointerCount >= 2) {
                pointF.x = motionEvent.getX(0);
                pointF.y = motionEvent.getY(0);
                pointF2.x = motionEvent.getX(1);
                float y = motionEvent.getY(1);
                pointF2.y = y;
                float f = pointF.x;
                pointF3.x = vp1.a(pointF2.x, f, 2.0f, f);
                float f2 = pointF.y;
                pointF3.y = vp1.a(y, f2, 2.0f, f2);
            } else {
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
                pointF2.x = Float.NaN;
                pointF2.y = Float.NaN;
                pointF3.x = Float.NaN;
                pointF3.y = Float.NaN;
            }
        }
        int action2 = motionEvent.getAction() & 255;
        if (action2 != 0) {
            if (action2 == 1) {
                this.d = 0;
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
                pointF2.x = Float.NaN;
                pointF2.y = Float.NaN;
            } else if (action2 == 2) {
                int i = this.d;
                if (i >= 2) {
                    b();
                    a();
                    return c(2);
                } else if (i > 2) {
                    return false;
                }
            } else if (action2 == 3) {
                if (this.d == 2) {
                    b();
                    a();
                    z = c(3);
                }
                this.d = 0;
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
                pointF2.x = Float.NaN;
                pointF2.y = Float.NaN;
            } else if (action2 == 5) {
                int i2 = this.d;
                if (i2 == 2) {
                    float f3 = pointF2.x - pointF.x;
                    float f4 = pointF2.y - pointF.y;
                    float sqrt = (float) Math.sqrt((double) ((f4 * f4) + (f3 * f3)));
                    this.e = sqrt;
                    this.f = sqrt;
                    float atan2 = (float) Math.atan2((double) (pointF2.y - pointF.y), (double) (pointF2.x - pointF.x));
                    this.g = atan2;
                    this.h = atan2;
                    return c(1);
                } else if (i2 > 2) {
                    return false;
                }
            } else if (action2 != 6) {
                return false;
            } else {
                int i3 = this.d;
                if (i3 == 2) {
                    b();
                    a();
                    return c(3);
                } else if (i3 > 2) {
                    return false;
                }
            }
        }
        return z;
    }
}
