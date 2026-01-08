package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* compiled from: SlidingSelectProcessor.kt */
/* loaded from: classes10.dex */
public abstract class otk {

    /* renamed from: a  reason: collision with root package name */
    public final View f8221a;
    public boolean b;
    public final Context c;
    public int e;
    public int f;
    public int g;
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public boolean m;
    public final int n;
    public boolean r;
    public final float s;
    public final int t;
    public int u;
    public final GestureDetector w;
    public int d = -1;
    public boolean l = true;
    public final Lazy o = LazyKt.lazy(new d(this));
    public final Lazy p = LazyKt.lazy(new e(this));
    public final Lazy q = LazyKt.lazy(new b(this));
    public int v = -1;
    public final a x = new a(this);

    /* compiled from: SlidingSelectProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public long f8222a = -1;
        public final /* synthetic */ otk b;

        public a(otk otk) {
            this.b = otk;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            int a2;
            int i;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.f8222a;
            int i2 = (j > -1 ? 1 : (j == -1 ? 0 : -1));
            otk otk = this.b;
            if (i2 != 0) {
                otk.u = ((Number) tgc.f(Integer.valueOf((int) (otk.s * ((float) ((int) (elapsedRealtime - j))))), Integer.valueOf(otk.b()), Integer.valueOf(otk.t))).intValue();
            }
            this.f8222a = elapsedRealtime;
            boolean z2 = false;
            otk.f8221a.scrollBy(0, otk.g);
            float f = otk.h;
            if (f == Float.MIN_VALUE) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                float f2 = otk.i;
                if (f2 == Float.MIN_VALUE) {
                    z2 = true;
                }
                if (!(z2 || (a2 = otk.a(f, f2, true)) == -1 || (i = otk.f) == a2)) {
                    otk.f = a2;
                    otk.e(otk.e, a2, i, true);
                }
            }
            if (otk.j) {
                ViewCompat.postOnAnimation(otk.f8221a, this);
            }
        }
    }

    /* compiled from: SlidingSelectProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ otk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(otk otk) {
            super(0);
            this.this$0 = otk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.c.getResources().getDimensionPixelSize(R$dimen.auto_sliding_trigger_height));
        }
    }

    /* compiled from: SlidingSelectProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c implements GestureDetector.OnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ otk f8223a;

        /* compiled from: SlidingSelectProcessor.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ MotionEvent $e;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MotionEvent motionEvent) {
                super(0);
                this.$e = motionEvent;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onLongPress event:" + this.$e;
            }
        }

        public c(otk otk) {
            this.f8223a = otk;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            otk otk = this.f8223a;
            otk.b = false;
            otk.d = -1;
            otk.v = otk.a(motionEvent.getX(), motionEvent.getY(), true);
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            kg8.i("SlidingSelectProcessor", new a(motionEvent), 2);
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            otk otk = this.f8223a;
            int a2 = otk.a(x, y, false);
            if (a2 != -1) {
                otk.c(a2);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0054  */
        @Override // android.view.GestureDetector.OnGestureListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onScroll(android.view.MotionEvent r5, android.view.MotionEvent r6, float r7, float r8) {
            /*
                r4 = this;
                java.lang.String r7 = "eventMove"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
                com.oplus.aiunit.vision.otk r4 = r4.f8223a
                boolean r7 = r4.l
                r8 = 0
                if (r7 != 0) goto L_0x000d
                return r8
            L_0x000d:
                int r7 = r4.d
                r0 = -1
                if (r7 != r0) goto L_0x0068
                boolean r7 = r4.r
                r1 = 1
                if (r7 == 0) goto L_0x0018
                goto L_0x004d
            L_0x0018:
                if (r5 != 0) goto L_0x001b
                return r8
            L_0x001b:
                float r7 = r5.getX()
                float r5 = r5.getY()
                float r2 = r6.getX()
                float r6 = r6.getY()
                float r2 = r2 - r7
                float r7 = java.lang.Math.abs(r2)
                float r6 = r6 - r5
                float r5 = java.lang.Math.abs(r6)
                float r6 = r7 * r7
                float r2 = r5 * r5
                float r2 = r2 + r6
                double r2 = (double) r2
                double r2 = java.lang.Math.sqrt(r2)
                float r6 = (float) r2
                int r2 = r4.n
                float r2 = (float) r2
                int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r6 >= 0) goto L_0x0049
                r5 = r0
                goto L_0x0050
            L_0x0049:
                int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r5 <= 0) goto L_0x004f
            L_0x004d:
                r5 = r8
                goto L_0x0050
            L_0x004f:
                r5 = r1
            L_0x0050:
                r4.d = r5
                if (r5 != 0) goto L_0x0068
                int r5 = r4.v
                if (r5 == r0) goto L_0x005f
                boolean r6 = r4.f(r5)
                if (r6 == 0) goto L_0x005f
                r8 = r1
            L_0x005f:
                r4.b = r8
                if (r8 == 0) goto L_0x0067
                r4.e = r5
                r4.f = r5
            L_0x0067:
                return r8
            L_0x0068:
                boolean r4 = r4.b
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.otk.c.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            return false;
        }
    }

    /* compiled from: SlidingSelectProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ otk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(otk otk) {
            super(0);
            this.this$0 = otk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.c.getResources().getDimensionPixelSize(R$dimen.auto_sliding_trigger_max_speed_height));
        }
    }

    /* compiled from: SlidingSelectProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ otk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(otk otk) {
            super(0);
            this.this$0 = otk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.c.getResources().getDimensionPixelSize(R$dimen.auto_sliding_trigger_height));
        }
    }

    public otk(View view) {
        Intrinsics.checkNotNullParameter(view, "targetView");
        this.f8221a = view;
        Context context = view.getContext();
        this.c = context;
        this.n = ViewConfiguration.get(context).getScaledTouchSlop();
        this.s = ((float) ResourceUtils.a(context, 200.0f)) / 1000.0f;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.common_sliding_select_auto_scroll_velocity_max);
        this.t = dimensionPixelSize;
        this.u = dimensionPixelSize;
        this.w = new GestureDetector(context, new c(this));
    }

    public abstract int a(float f, float f2, boolean z);

    public abstract int b();

    public abstract void c(int i);

    public abstract void d();

    public abstract void e(int i, int i2, int i3, boolean z);

    public abstract boolean f(int i);

    public boolean g(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() == 0) {
            this.k = true;
        }
        if (!this.k) {
            kg8.o("SlidingSelectProcessor", "processInterceptTouchEvent. have not received ACTION_DOWN event, skip this touch event.", null);
            return false;
        }
        if (this.w.onTouchEvent(motionEvent) || this.b) {
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getPointerCount() > 1) {
            this.k = false;
            i();
        }
        return z;
    }

    public final void h(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int i;
        int a2;
        int i2;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (!(action == 3 || action == 6)) {
                        return;
                    }
                }
            }
            i();
            return;
        }
        if (this.b && this.l) {
            if (!(this.j || (a2 = a(motionEvent.getX(), motionEvent.getY(), true)) == -1 || (i2 = this.f) == a2)) {
                this.f = a2;
                e(this.e, a2, i2, false);
            }
            if (this.b) {
                int y = (int) motionEvent.getY();
                View view = this.f8221a;
                int height = view.getHeight();
                int intValue = ((Number) this.o.getValue()).intValue();
                int intValue2 = ((Number) this.p.getValue()).intValue();
                int intValue3 = ((Number) this.q.getValue()).intValue();
                int i3 = this.u;
                int i4 = height - intValue3;
                int i5 = intValue + intValue2;
                if (y < i5) {
                    z = true;
                } else {
                    z = false;
                }
                if (y > i4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    if (y <= 0 || y >= intValue) {
                        i = -MathKt.roundToInt(((float) i3) * (1.0f - (((float) (((Number) tgc.f(Integer.valueOf(y), Integer.valueOf(intValue), Integer.valueOf(i5))).intValue() - intValue)) / ((float) intValue2))));
                    } else {
                        i = -i3;
                    }
                } else if (z2) {
                    i = MathKt.roundToInt(((float) i3) * (((float) ((Number) tgc.f(Integer.valueOf(y - i4), 0, Integer.valueOf(intValue3))).intValue()) / ((float) intValue3)));
                } else {
                    i = 0;
                }
                this.g = i;
                a aVar = this.x;
                if (i == 0) {
                    this.h = Float.MIN_VALUE;
                    this.i = Float.MIN_VALUE;
                    this.j = false;
                    view.removeCallbacks(aVar);
                    return;
                }
                this.h = motionEvent.getX();
                this.i = motionEvent.getY();
                if (!this.j) {
                    this.j = true;
                    view.removeCallbacks(aVar);
                    ViewCompat.postOnAnimation(view, aVar);
                }
            }
        }
    }

    public final void i() {
        this.e = -1;
        this.f = -1;
        this.h = Float.MIN_VALUE;
        this.i = Float.MIN_VALUE;
        this.j = false;
        this.f8221a.removeCallbacks(this.x);
        if (this.b) {
            this.b = false;
            d();
        }
        this.d = -1;
    }
}
