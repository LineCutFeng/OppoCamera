package com.oplus.gallery.videoeditorpage.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.view.animation.Transformation;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.scroll.SpringOverScroller;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.a65;
import com.oplus.aiunit.vision.c2n;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.tfm;
import com.oplus.aiunit.vision.tgc;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$integer;
import com.oplus.gallery.videoeditorpage.R$styleable;

/* loaded from: classes11.dex */
public class RuleScrollerView extends View {
    public static final /* synthetic */ int u0 = 0;
    public int A;
    public float B;
    public int C;
    public int D;
    public float E;
    public int F;
    public boolean G;
    public a H;
    public boolean O;
    public int P;
    public SpringOverScroller Q;
    public GestureDetector R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public int W;

    /* renamed from: a  reason: collision with root package name */
    public final PathInterpolator f15893a;
    public int a0;
    public final PathInterpolator b;
    public int b0;
    public final d c;
    public boolean c0;
    public Paint d;
    public int d0;
    public Paint e;
    public int e0;
    public Paint f;
    public int f0;
    public Paint g;
    public float g0;
    public Paint h;
    public AnimatorSet h0;
    public TextPaint i;
    public final long i0;
    public Paint j;
    public final long j0;
    public Paint k;
    public float k0;
    public int l;
    public b l0;
    public int m;
    public int m0;
    public int n;
    public boolean n0;
    public float o;
    public boolean o0;
    public int p;
    public boolean p0;
    public int q;
    public VelocityTracker q0;
    public int r;
    public int r0;
    public int s;
    public boolean s0;
    public float t;
    public boolean t0;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* loaded from: classes11.dex */
    public interface a {
        void a();

        void b(boolean z);

        void d();

        boolean f();
    }

    /* loaded from: classes11.dex */
    public class b extends Animation {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f15894a;

        public b(boolean z) {
            this.f15894a = z;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            RuleScrollerView ruleScrollerView = RuleScrollerView.this;
            Paint paint = ruleScrollerView.h;
            if (!this.f15894a) {
                f = 1.0f - f;
            }
            paint.setAlpha((int) (f * 0.3f * 255.0f));
            ruleScrollerView.invalidate();
        }
    }

    /* loaded from: classes11.dex */
    public class c extends Animation {
        public c() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            int i;
            if (f < 0.18604651f) {
                i = (int) ((1.0f - (((f * 430.0f) / 80.0f) * 0.5f)) * 255.0f);
            } else {
                i = (int) (((((f - 0.18604651f) * 0.5f) / 0.81395346f) + 0.5f) * 255.0f);
            }
            RuleScrollerView ruleScrollerView = RuleScrollerView.this;
            float f2 = (float) i;
            ruleScrollerView.g.setAlpha((int) (0.5f * f2));
            ruleScrollerView.i.setAlpha(Math.min(i, (int) AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP));
            ruleScrollerView.d.setAlpha((int) (f2 * 0.8f));
            ruleScrollerView.invalidate();
        }
    }

    /* loaded from: classes11.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public volatile boolean f15896a = false;
        public volatile boolean b = false;
        public final tfm c = new tfm();

        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f15896a = true;
            this.b = false;
            if (!RuleScrollerView.this.Q.isCOUIFinished() && !RuleScrollerView.this.j()) {
                RuleScrollerView.this.invalidate();
                if (this.f15896a) {
                    this.b = true;
                } else {
                    RuleScrollerView ruleScrollerView = RuleScrollerView.this;
                    ruleScrollerView.removeCallbacks(this);
                    ruleScrollerView.postOnAnimation(this);
                }
            }
            if (this.b) {
                RuleScrollerView ruleScrollerView2 = RuleScrollerView.this;
                ruleScrollerView2.removeCallbacks(this);
                ruleScrollerView2.postOnAnimation(this);
            } else if (RuleScrollerView.this.Q.isCOUIFinished()) {
                RuleScrollerView ruleScrollerView3 = RuleScrollerView.this;
                ruleScrollerView3.removeCallbacks(this);
                ruleScrollerView3.Q.abortAnimation();
            }
            this.f15896a = false;
        }
    }

    public RuleScrollerView(Context context) {
        this(context, null);
    }

    private int getScrollDistance() {
        int i;
        int scrollPositionByOrientation = getScrollPositionByOrientation();
        if (h()) {
            i = this.P - scrollPositionByOrientation;
        } else {
            i = scrollPositionByOrientation;
        }
        this.r0 = i;
        return ((Integer) tgc.f(Integer.valueOf(scrollPositionByOrientation), 0, Integer.valueOf(this.P))).intValue();
    }

    private int getScrollPositionByOrientation() {
        if (i()) {
            return getScrollY();
        }
        return getScrollX();
    }

    private void setPaintAlpha(float f) {
        this.e.setAlpha((int) (255.0f * f));
        this.d.setAlpha((int) (204.0f * f));
        this.i.setAlpha((int) (140.0f * f));
        this.g.setAlpha((int) (f * 127.5f));
    }

    public final boolean a() {
        a aVar = this.H;
        if (aVar == null || !aVar.f()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0022 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.graphics.Canvas r8) {
        /*
        // Method dump skipped, instructions count: 231
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.RuleScrollerView.b(android.graphics.Canvas):void");
    }

    public final float c(int i) {
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        float f3;
        int i5 = (this.s - 1) * this.p;
        if (h()) {
            i2 = i5 - i;
        } else {
            i2 = i;
        }
        int i6 = this.p;
        if (i6 != 0) {
            i3 = i2 % i6;
            i4 = i2 / i6;
        } else {
            i3 = 0;
            i4 = 0;
        }
        int i7 = this.s;
        if (i4 == i7 - 1) {
            return (float) this.m;
        }
        if (i4 != i7 - 2 || i6 == 0) {
            if (i6 == 0) {
                return 0.0f;
            }
            if (this.c0) {
                f3 = (float) this.l;
                f = (float) i;
                f2 = (float) this.n;
            } else {
                f3 = (float) this.l;
                f = (float) i;
                f2 = this.o;
            }
        } else if (this.c0) {
            return ((((float) i3) * this.t) / ((float) i6)) + ((float) ((i4 * this.n) + this.l));
        } else {
            f3 = (((float) i4) * this.o) + ((float) this.l);
            f = (float) i3;
            f2 = this.t;
        }
        return ((f * f2) / ((float) i6)) + f3;
    }

    @Override // android.view.View
    public final void computeScroll() {
        int i;
        if (this.Q.computeScrollOffset()) {
            scrollTo(this.Q.getCOUICurrX(), this.Q.getCOUICurrY());
            invalidate();
        } else if (a()) {
            if (i()) {
                i = this.Q.getCOUICurrY();
            } else {
                i = this.Q.getCOUICurrX();
            }
            int round = Math.round(c(i));
            if (this.F == round) {
                l(round);
            }
        }
        if (this.s0 && !this.Q.computeScrollOffset() && !this.c0) {
            k(this.F, false);
            this.s0 = false;
        }
    }

    public final int d(int i) {
        int i2;
        float f;
        int i3;
        int i4;
        float f2 = this.o;
        int i5 = 0;
        if (f2 != 0.0f) {
            int i6 = this.l;
            i2 = (int) (((float) (i - i6)) / f2);
            f = ((float) (i - i6)) % f2;
        } else {
            f = 0.0f;
            i2 = 0;
        }
        boolean z = this.c0;
        if (z && (i4 = this.n) != 0) {
            int i7 = this.l;
            i2 = (i - i7) / i4;
            f = (float) ((i - i7) % i4);
        }
        int i8 = this.s;
        int i9 = this.p;
        int i10 = (i8 - 1) * i9;
        if (i2 == i8 - 1) {
            i5 = i10;
        } else {
            if (i2 == i8 - 2) {
                float f3 = this.t;
                if (f3 != 0.0f) {
                    i5 = Math.round(((f * ((float) i9)) / f3) + ((float) (i2 * i9)));
                }
            }
            if (z && (i3 = this.n) != 0) {
                i5 = Math.round(((f * ((float) i9)) / ((float) i3)) + ((float) (i2 * i9)));
            } else if (f2 != 0.0f) {
                i5 = Math.round(((f * ((float) i9)) / f2) + ((float) (i2 * i9)));
            }
        }
        if (h()) {
            return i10 - i5;
        }
        return i5;
    }

    public final void e() {
        float f;
        if (this.Q == null) {
            this.Q = new SpringOverScroller(getContext());
        }
        if (i()) {
            f = 2.15f;
        } else {
            f = 3.2f;
        }
        this.Q.setSpringBackTensionMultiple(f);
    }

    public final void f() {
        int i;
        int i2;
        if (this.O) {
            int i3 = this.m - this.l;
            if (!this.c0 || (i2 = this.n) == 0) {
                float f = this.o;
                if (f != 0.0f) {
                    float f2 = (float) i3;
                    this.t = f2 % f;
                    int round = Math.round(f2 / f) + 1;
                    this.s = round;
                    float f3 = this.t;
                    if (f3 != 0.0f) {
                        round++;
                    }
                    this.s = round;
                    if (f3 == 0.0f) {
                        f3 = this.o;
                    }
                    this.t = f3;
                }
            } else {
                float f4 = (float) (i3 % i2);
                this.t = f4;
                int i4 = (i3 / i2) + 1;
                this.s = i4;
                if (f4 != 0.0f) {
                    i4++;
                }
                this.s = i4;
                if (f4 == 0.0f) {
                    f4 = (float) i2;
                }
                this.t = f4;
            }
            if (i()) {
                i = this.r;
            } else {
                i = this.q;
            }
            this.A = i / 2;
            this.P = (this.s - 1) * this.p;
            this.O = false;
        }
    }

    public final boolean g() {
        boolean z;
        boolean z2;
        if (getScrollPositionByOrientation() < 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        int scrollPositionByOrientation = getScrollPositionByOrientation();
        if (scrollPositionByOrientation <= 0 || scrollPositionByOrientation <= this.P) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return getTopFadingEdgeStrength();
    }

    public int getCurrentValue() {
        return this.F;
    }

    public int getEndValue() {
        return this.m;
    }

    public float getHighPrecisionValue() {
        return c(getScrollDistance());
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (i() || !isHorizontalFadingEdgeEnabled()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public int getMinPrecise() {
        return this.n;
    }

    public float getMinScaleValue() {
        return this.o;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        return getLeftFadingEdgeStrength();
    }

    public int getScaleLineAlignment() {
        return this.e0;
    }

    public int getScrollerIndex() {
        return this.r0 / this.p;
    }

    public int getStartValue() {
        return this.l;
    }

    public int getTextColor() {
        return this.b0;
    }

    public float getTextSize() {
        return this.B;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (!i() || !isVerticalFadingEdgeEnabled()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public int getWholeMinSpaceNumber() {
        return this.C;
    }

    public int getWholePaintColor() {
        return this.T;
    }

    public final boolean h() {
        boolean z;
        if (getLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z || i()) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        if (this.z == 1) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        int i;
        int i2;
        int i3;
        int i4;
        if (!g()) {
            return false;
        }
        int scrollX = getScrollX();
        int i5 = this.P;
        if (i()) {
            i3 = getScrollY();
            i4 = 0;
            i2 = 0;
            i = this.P;
        } else {
            i4 = scrollX;
            i3 = 0;
            i = 0;
            i2 = i5;
        }
        boolean springBack = this.Q.springBack(i4, i3, 0, i2, 0, i);
        if (springBack) {
            invalidate();
        }
        return springBack;
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        long j;
        if (i()) {
            i2 = 0;
        } else {
            i2 = d(i);
        }
        if (i()) {
            i3 = d(i);
        } else {
            i3 = 0;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.h0.end();
            this.h0 = null;
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "scrollX", i2);
        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(this, "scrollY", i3);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        if (z) {
            j = 50;
        } else {
            j = this.i0;
        }
        animatorSet2.setDuration(j);
        this.h0.setInterpolator(this.b);
        this.h0.playTogether(ofInt, ofInt2);
        this.h0.start();
    }

    public final void l(int i) {
        a aVar = this.H;
        if (aVar != null) {
            ((Integer) tgc.f(Integer.valueOf(i), Integer.valueOf(this.l), Integer.valueOf(this.m))).intValue();
            aVar.a();
        }
    }

    public final void m(int i, boolean z) {
        a aVar = this.H;
        if (aVar != null) {
            ((Integer) tgc.f(Integer.valueOf(i), Integer.valueOf(this.l), Integer.valueOf(this.m))).intValue();
            aVar.b(z);
            this.S = true;
        }
    }

    public final void n() {
        if (this.Q != null) {
            d dVar = this.c;
            RuleScrollerView ruleScrollerView = RuleScrollerView.this;
            ruleScrollerView.removeCallbacks(dVar);
            ruleScrollerView.Q.abortAnimation();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(boolean r4) {
        /*
            r3 = this;
            com.oplus.gallery.videoeditorpage.widget.RuleScrollerView$b r0 = r3.l0
            if (r0 != 0) goto L_0x0005
            goto L_0x000c
        L_0x0005:
            boolean r1 = r0.f15894a
            if (r1 == r4) goto L_0x000e
            r0.cancel()
        L_0x000c:
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 == 0) goto L_0x0029
            com.oplus.gallery.videoeditorpage.widget.RuleScrollerView$b r0 = new com.oplus.gallery.videoeditorpage.widget.RuleScrollerView$b
            r0.<init>(r4)
            r3.l0 = r0
            long r1 = r3.j0
            r0.setDuration(r1)
            com.oplus.gallery.videoeditorpage.widget.RuleScrollerView$b r4 = r3.l0
            android.view.animation.PathInterpolator r0 = r3.f15893a
            r4.setInterpolator(r0)
            com.oplus.gallery.videoeditorpage.widget.RuleScrollerView$b r4 = r3.l0
            r3.startAnimation(r4)
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.RuleScrollerView.o(boolean):void");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Paint paint;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Paint paint2;
        Paint paint3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        if (getWidth() > 0 && getHeight() > 0) {
            f();
            int scrollDistance = getScrollDistance();
            if (i()) {
                i = this.r;
            } else {
                i = this.q;
            }
            int i23 = 2;
            int i24 = 1;
            int i25 = ((i / 2) / this.p) + 1;
            Math.max(this.v, this.y);
            int i26 = this.u / 2;
            int i27 = scrollDistance / this.p;
            int i28 = 0;
            int max = Math.max(i27 - i25, 0);
            int i29 = i27 + i25;
            int i30 = this.s;
            if (i29 >= i30) {
                i29 = i30 - 1;
            }
            int i31 = i29;
            int i32 = max;
            while (i32 <= i31) {
                if (i()) {
                    if (!this.c0 || (i22 = this.d0) == 0) {
                        int i33 = this.e0;
                        if (i33 != i24) {
                            if (i33 != i23) {
                                int i34 = this.q;
                                i20 = (i34 - this.v) / i23;
                                i21 = i34 - i20;
                            } else {
                                i21 = this.q;
                                i20 = i21 - this.v;
                            }
                            i8 = i21;
                            i9 = i20;
                            int i35 = (this.p * i32) + this.A;
                            i7 = (i35 - i26) - i28;
                            i6 = i35 + i26;
                        } else {
                            i19 = this.v;
                            i8 = i19;
                            i9 = i28;
                            int i35 = (this.p * i32) + this.A;
                            i7 = (i35 - i26) - i28;
                            i6 = i35 + i26;
                        }
                    } else {
                        if (i32 % i22 == 0) {
                            i19 = this.w;
                        } else {
                            i19 = this.v;
                        }
                        int i36 = this.e0;
                        if (i36 != i24) {
                            if (i36 != i23) {
                                int i37 = this.q;
                                i9 = (i37 - i19) / i23;
                                i8 = i37 - i9;
                            } else {
                                i8 = this.q;
                                i9 = i8 - i19;
                            }
                            int i35 = (this.p * i32) + this.A;
                            i7 = (i35 - i26) - i28;
                            i6 = i35 + i26;
                        }
                        i8 = i19;
                        i9 = i28;
                        int i35 = (this.p * i32) + this.A;
                        i7 = (i35 - i26) - i28;
                        i6 = i35 + i26;
                    }
                } else if (!this.c0 || (i16 = this.d0) == 0) {
                    int i38 = this.e0;
                    if (i38 != i24) {
                        if (i38 != i23) {
                            int i39 = this.r;
                            i13 = this.D;
                            i14 = ((i39 - this.v) - i13) / i23;
                            i15 = i39 - i14;
                        } else {
                            i15 = this.r;
                            i13 = this.D;
                            i14 = (i15 - this.v) - i13;
                        }
                        i6 = i15 - i13;
                        i7 = i14;
                        int i40 = (this.p * i32) + this.A;
                        i9 = (i40 - i26) - i28;
                        i8 = i40 + i26;
                    } else {
                        i12 = this.v;
                        i6 = i12;
                        i7 = i28;
                        int i40 = (this.p * i32) + this.A;
                        i9 = (i40 - i26) - i28;
                        i8 = i40 + i26;
                    }
                } else {
                    if (i32 % i16 == 0) {
                        i12 = this.w;
                    } else {
                        i12 = this.v;
                    }
                    int i41 = this.e0;
                    if (i41 != i24) {
                        if (i41 != i23) {
                            int i42 = this.y;
                            i18 = (i42 - i12) / i23;
                            i17 = i42 - i18;
                        } else {
                            i17 = this.y;
                            i18 = i17 - i12;
                        }
                        i7 = i18;
                        i6 = i17;
                        int i40 = (this.p * i32) + this.A;
                        i9 = (i40 - i26) - i28;
                        i8 = i40 + i26;
                    }
                    i6 = i12;
                    i7 = i28;
                    int i40 = (this.p * i32) + this.A;
                    i9 = (i40 - i26) - i28;
                    i8 = i40 + i26;
                }
                if (h()) {
                    i10 = (this.s - i32) - 1;
                } else {
                    i10 = i32;
                }
                boolean z3 = this.c0;
                if (z3 || !(i10 % this.C == 0 || i32 == this.f0)) {
                    paint2 = this.g;
                } else {
                    paint2 = this.d;
                }
                if (z3 || !(i10 % this.C == 0 || i32 == this.f0)) {
                    paint3 = this.k;
                } else {
                    paint3 = this.j;
                }
                if (i()) {
                    float[] fArr = new float[16];
                    float f = (float) i9;
                    float f2 = this.E;
                    float f3 = f + f2;
                    fArr[i28] = f3;
                    float f4 = (float) i7;
                    fArr[i24] = f4;
                    float f5 = (float) i8;
                    float f6 = f5 - f2;
                    fArr[2] = f6;
                    fArr[3] = f4;
                    fArr[4] = f5;
                    float f7 = f4 - f2;
                    fArr[5] = f7;
                    fArr[6] = f5;
                    float f8 = (float) i6;
                    float f9 = f2 + f8;
                    fArr[7] = f9;
                    fArr[8] = f6;
                    fArr[9] = f8;
                    fArr[10] = f3;
                    fArr[11] = f8;
                    fArr[12] = f;
                    fArr[13] = f9;
                    fArr[14] = f;
                    fArr[15] = f7;
                    canvas.drawLines(fArr, paint3);
                    i11 = i31;
                } else {
                    float f10 = (float) i9;
                    float f11 = this.E;
                    float f12 = f10 - f11;
                    float f13 = (float) i7;
                    i11 = i31;
                    float f14 = (float) i8;
                    float f15 = f14 + f11;
                    float f16 = f13 + f11;
                    float f17 = (float) i6;
                    float f18 = f17 - f11;
                    canvas.drawLines(new float[]{f12, f13, f15, f13, f14, f16, f14, f18, f15, f17, f12, f17, f10, f18, f10, f16}, paint3);
                }
                canvas.drawRect((float) i9, (float) i7, (float) i8, (float) i6, paint2);
                i32++;
                i31 = i11;
                i23 = 2;
                i24 = 1;
                i28 = 0;
            }
            if (this.c0) {
                if (getCurrentValue() != this.f0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o(z2);
                b(canvas);
            } else {
                if (this.r0 == this.f0 * this.p) {
                    z = true;
                } else {
                    z = false;
                }
                o(z);
                b(canvas);
            }
            if (this.n0) {
                if (this.t0) {
                    paint = this.f;
                } else {
                    paint = this.e;
                }
                if (i()) {
                    int scrollY = ((getScrollY() + this.A) - i26) - 0;
                    int scrollY2 = getScrollY() + this.A + i26;
                    int i43 = this.e0;
                    if (i43 == 1) {
                        i5 = this.y;
                        i4 = 0;
                    } else if (i43 != 2) {
                        int i44 = this.q;
                        int i45 = this.y;
                        i4 = (i44 - i45) / 2;
                        i5 = (i44 + i45) / 2;
                    } else {
                        i5 = this.q;
                        i4 = i5 - this.y;
                    }
                    float f19 = (float) i4;
                    float f20 = (float) scrollY;
                    float f21 = (float) i5;
                    float f22 = (float) scrollY2;
                    canvas.drawRect(f19, f20, f21, f22, this.j);
                    canvas.drawRect(f19, f20, f21, f22, paint);
                    return;
                }
                int scrollX = ((getScrollX() + this.A) - i26) - 0;
                int scrollX2 = getScrollX() + this.A + i26;
                int i46 = this.e0;
                if (i46 == 1) {
                    i2 = 0;
                    i3 = this.y;
                } else if (i46 != 2) {
                    int i47 = this.r;
                    int i48 = this.y;
                    int i49 = this.D;
                    i2 = ((i47 - i48) - i49) / 2;
                    i3 = ((i47 + i48) - i49) / 2;
                } else {
                    int i50 = this.r;
                    int i51 = this.D;
                    i2 = (i50 - this.y) - i51;
                    i3 = i50 - i51;
                }
                float f23 = (float) scrollX;
                float f24 = (float) i2;
                float f25 = (float) scrollX2;
                float f26 = (float) i3;
                canvas.drawRect(f23, f24, f25, f26, this.j);
                canvas.drawRect(f23, f24, f25, f26, paint);
            }
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (!(getWidth() == this.q && getHeight() == this.r)) {
            this.q = getWidth();
            this.r = getHeight();
            this.O = true;
        }
        if (z) {
            int i6 = 0;
            this.S = false;
            int i7 = this.F;
            if (i()) {
                i5 = 0;
            } else {
                i5 = d(i7);
            }
            int i8 = this.F;
            if (i()) {
                i6 = d(i8);
            }
            scrollTo(i5, i6);
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        int i5;
        boolean z;
        super.onScrollChanged(i, i2, i3, i4);
        AnimatorSet animatorSet = this.h0;
        if (animatorSet == null || !animatorSet.isRunning()) {
            if (i()) {
                i5 = i2;
            } else {
                i5 = i;
            }
            int round = Math.round(c(i5));
            if (this.G || round != this.F) {
                this.F = round;
                if (h()) {
                    this.r0 = Math.round(((float) ((this.m - this.F) * this.p)) / this.o);
                } else {
                    this.r0 = Math.round(((float) ((this.F - this.l) * this.p)) / this.o);
                }
                m(this.F, this.S);
                if (!i() ? this.Q.getCOUIFinalX() != i : this.Q.getCOUIFinalY() != i2) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    n();
                    if (this.c0) {
                        k(this.F, false);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0031, code lost:
        if (r0 != 3) goto L_0x0134;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
        // Method dump skipped, instructions count: 309
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.RuleScrollerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentValue(int i) {
        int i2;
        int i3;
        if (this.F != i || this.O) {
            this.F = i;
            if (i > this.m) {
                this.F = this.l;
            }
            invalidate();
            f();
            int i4 = this.F;
            if (i()) {
                i2 = 0;
            } else {
                i2 = d(i4);
            }
            int i5 = this.F;
            if (i()) {
                i3 = d(i5);
            } else {
                i3 = 0;
            }
            this.S = false;
            AnimatorSet animatorSet = this.h0;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.h0.cancel();
            }
            scrollTo(i2, i3);
        }
    }

    public void setDefaultIndex(int i) {
        boolean z;
        if (this.f0 != i) {
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        this.f0 = i;
        if (this.c0) {
            this.g0 = (float) i;
            return;
        }
        int i2 = this.m;
        int i3 = this.l;
        this.g0 = (float) ((((i2 - i3) * i) / (this.s - 1)) + i3);
    }

    public void setEnablePaintAlpha(boolean z) {
        float f;
        clearAnimation();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        setPaintAlpha(f);
        this.n0 = z;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        clearAnimation();
        if (!z) {
            n();
        }
        super.setEnabled(z);
    }

    public void setEndValue(int i) {
        boolean z;
        if (this.m != i) {
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        this.m = i;
        if (z) {
            f();
        }
        invalidate();
    }

    public void setMinPrecise(int i) {
        boolean z;
        if (this.n != i) {
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        this.n = i;
        invalidate();
    }

    public void setMinPrecisePixel(int i) {
        boolean z;
        if (this.p != i) {
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        this.p = i;
        invalidate();
    }

    public void setMinScaleValue(float f) {
        boolean z;
        if (this.o != f) {
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        this.o = f;
    }

    public void setNeedHighPrecision(boolean z) {
        this.G = z;
    }

    public void setOnSelectValueChangeListener(a aVar) {
        this.H = aVar;
    }

    public void setOrientation(int i) {
        boolean z;
        int i2;
        if (this.z != i) {
            if ((!i() || !isVerticalFadingEdgeEnabled()) && (!(!i()) || !isHorizontalFadingEdgeEnabled())) {
                z = false;
            } else {
                z = true;
            }
            this.z = i;
            if (z) {
                if (i()) {
                    setVerticalFadingEdgeEnabled(true);
                    setHorizontalFadingEdgeEnabled(false);
                } else {
                    setVerticalFadingEdgeEnabled(false);
                    setHorizontalFadingEdgeEnabled(true);
                }
            }
            f();
            Context context = getContext();
            if (context != null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                if (i()) {
                    i2 = displayMetrics.heightPixels;
                } else {
                    i2 = displayMetrics.widthPixels;
                }
                this.m0 = i2;
            }
            e();
            requestLayout();
        }
    }

    public void setScaleLineAlignment(int i) {
        if (this.e0 != i) {
            this.e0 = i;
            invalidate();
        }
    }

    public void setStartValue(int i) {
        boolean z;
        if (this.l != i) {
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        this.l = i;
        if (z) {
            f();
        }
        invalidate();
    }

    public void setTextColor(int i) {
        this.b0 = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.B = f;
        this.i.setTextSize(f);
        this.i.ascent();
        this.i.descent();
        this.i.ascent();
        invalidate();
    }

    public void setWholeMinSpaceNumber(int i) {
        boolean z;
        if (this.C != i) {
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        this.C = i;
        invalidate();
    }

    public void setWholePaintColor(int i) {
        this.T = i;
        invalidate();
    }

    public RuleScrollerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RuleScrollerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        new c();
        this.f15893a = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        this.b = new PathInterpolator(0.3f, 0.0f, 0.0f, 1.0f);
        this.c = new d();
        this.z = 0;
        this.F = Integer.MIN_VALUE;
        this.G = false;
        this.O = true;
        this.S = true;
        this.c0 = false;
        int a2 = e0m.a(getContext());
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = Integer.MIN_VALUE;
        this.g0 = 0.0f;
        this.i0 = 300;
        this.j0 = 180;
        this.n0 = true;
        this.o0 = false;
        this.p0 = false;
        this.q0 = null;
        this.r0 = -1;
        this.s0 = false;
        this.t0 = false;
        Resources resources = getResources();
        this.l = resources.getInteger(R$integer.rule_scroller_view_default_start_value);
        resources.getDimensionPixelSize(R$dimen.rule_scroller_view_text_margin_top);
        this.m = resources.getInteger(R$integer.rule_scroller_view_default_end_value);
        this.p = resources.getDimensionPixelSize(R$dimen.rule_scroller_view_default_min_precise_width_value);
        this.n = resources.getInteger(R$integer.rule_scroller_view_default_min_precise_value);
        TypedValue typedValue = new TypedValue();
        resources.getValue(R$dimen.rule_scroller_view_min_scale_value, typedValue, true);
        float f = typedValue.getFloat();
        this.o = f;
        if (f == 0.0f) {
            this.o = 1.0f;
        }
        if (this.c0) {
            this.u = resources.getDimensionPixelSize(R$dimen.rule_scroller_view_portrait_blur_line_width);
        } else {
            this.u = resources.getDimensionPixelSize(R$dimen.rule_scroller_view_default_line_width);
        }
        this.B = a65.g((float) resources.getDimensionPixelSize(R$dimen.rule_scroller_view_default_text_size), resources.getConfiguration().fontScale, 2);
        this.T = resources.getColor(R$color.rule_scroller_view_whole_line_color, null);
        this.U = resources.getColor(R$color.rule_scroller_view_line_color, null);
        this.b0 = resources.getColor(R$color.rule_scroller_view_text_color, null);
        this.V = resources.getColor(R$color.rule_scroller_view_frame_color, null);
        this.W = resources.getColor(R$color.rule_scroller_view_whole_frame_color, null);
        this.C = resources.getInteger(R$integer.rule_scroller_view_default_whole_space_number);
        this.D = resources.getDimensionPixelSize(R$dimen.video_editor_rule_margin_bottom);
        this.E = (float) getResources().getDimensionPixelSize(R$dimen.video_editor_rule_frame_width);
        resources.getDimensionPixelSize(R$dimen.video_editor_rule_point_margin_bottom);
        this.a0 = getResources().getColor(R$color.rule_scroller_view_shadow_color, null);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RuleScrollerView);
            this.l = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_startValue, this.l);
            this.m = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_endValue, this.m);
            this.F = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_currentValue, this.F);
            this.n = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_minPreciseValue, this.n);
            this.o = obtainStyledAttributes.getFloat(R$styleable.RuleScrollerView_minScaleValue, this.o);
            this.C = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_wholeMinSpaceNumber, this.C);
            this.p = obtainStyledAttributes.getDimensionPixelSize(R$styleable.RuleScrollerView_minPreciseLength, this.p);
            this.T = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_wholeLineColor, this.T);
            this.x = obtainStyledAttributes.getDimensionPixelSize(R$styleable.RuleScrollerView_pointTop, this.x);
            this.k0 = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.RuleScrollerView_pointRadius, 0);
            this.U = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_lineColor, this.U);
            this.c0 = obtainStyledAttributes.getBoolean(R$styleable.RuleScrollerView_isUnevenScales, this.c0);
            this.d0 = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_interval, this.d0);
            float dimension = obtainStyledAttributes.getDimension(R$styleable.RuleScrollerView_textSize, -1.0f);
            if (dimension >= 0.0f) {
                this.B = a65.g(dimension, context.getResources().getConfiguration().fontScale, 2);
            }
            this.b0 = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_textColor, this.b0);
            this.v = obtainStyledAttributes.getDimensionPixelSize(R$styleable.RuleScrollerView_lineHeight, 0);
            this.w = obtainStyledAttributes.getDimensionPixelSize(R$styleable.RuleScrollerView_maxLineHeight, 0);
            this.y = obtainStyledAttributes.getDimensionPixelSize(R$styleable.RuleScrollerView_indicatorHeight, 0);
            Context context2 = getContext();
            if (context2 != null) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                this.m0 = i() ? displayMetrics.heightPixels : displayMetrics.widthPixels;
            }
            setOrientation(obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_ruleOrientation, 0));
            obtainStyledAttributes.getDimensionPixelSize(R$styleable.RuleScrollerView_floatingTextMargin, 0);
            obtainStyledAttributes.getString(R$styleable.RuleScrollerView_unitText);
            this.e0 = obtainStyledAttributes.getInt(R$styleable.RuleScrollerView_scaleLineAlignment, 0);
            obtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.d = paint;
        paint.setColor(this.T);
        this.d.setAlpha(EventType.SCENE_MODE_CAMERA);
        this.d.setShadowLayer(12.0f, 0.0f, 0.0f, this.a0);
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setColor(this.T);
        this.e.setAlpha(255);
        this.e.setShadowLayer(12.0f, 0.0f, 0.0f, this.a0);
        Paint paint3 = new Paint();
        this.f = paint3;
        paint3.setAlpha(255);
        this.f.setShadowLayer(12.0f, 0.0f, 0.0f, this.a0);
        this.f.setColor(a2);
        this.f.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f.setStrokeWidth((float) ResourceUtils.a(getContext(), 0.66f));
        Paint paint4 = new Paint();
        this.g = paint4;
        paint4.setColor(this.U);
        this.g.setAlpha(127);
        this.g.setShadowLayer(12.0f, 0.0f, 0.0f, this.a0);
        Paint paint5 = new Paint();
        this.k = paint5;
        paint5.setColor(this.V);
        this.k.setAlpha(25);
        this.k.setStyle(Paint.Style.STROKE);
        this.k.setStrokeWidth(this.E);
        Paint paint6 = new Paint();
        this.j = paint6;
        paint6.setColor(this.W);
        this.j.setAlpha(51);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(this.E);
        Paint paint7 = new Paint();
        this.h = paint7;
        paint7.setColor(this.U);
        this.h.setAlpha(76);
        this.h.setShadowLayer(12.0f, 0.0f, 0.0f, this.a0);
        TextPaint textPaint = new TextPaint(1);
        this.i = textPaint;
        textPaint.setTypeface((Typeface) c2n.e.getValue());
        this.i.setColor(this.b0);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setTextSize(this.B);
        this.i.setTextAlign(Paint.Align.CENTER);
        this.i.setAlpha(AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP);
        this.i.setShadowLayer(12.0f, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
        this.i.ascent();
        this.i.descent();
        this.i.ascent();
        e();
        if (this.R == null) {
            GestureDetector gestureDetector = new GestureDetector(getContext(), new b(this));
            this.R = gestureDetector;
            gestureDetector.setIsLongpressEnabled(false);
        }
        if (this.F == Integer.MIN_VALUE) {
            this.F = this.l;
        }
        setCurrentValue(this.F);
        f();
    }
}
