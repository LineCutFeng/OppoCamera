package com.oplus.gallery.photoeditor.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import com.oplus.aiunit.vision.tfm;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.vzl;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$styleable;

/* loaded from: classes10.dex */
public class RuleScrollerView extends View {
    public static final /* synthetic */ int v0 = 0;
    public int A;
    public int B;
    public float C;
    public int D;
    public int E;
    public float F;
    public int G;
    public boolean H;
    public a O;
    public boolean P;
    public int Q;
    public SpringOverScroller R;
    public GestureDetector S;
    public boolean T;
    public int U;
    public int V;
    public int W;

    /* renamed from: a  reason: collision with root package name */
    public final c f15157a;
    public int a0;
    public final PathInterpolator b;
    public int b0;
    public final PathInterpolator c;
    public int c0;
    public final d d;
    public boolean d0;
    public Paint e;
    public int e0;
    public Paint f;
    public int f0;
    public Paint g;
    public int g0;
    public Paint h;
    public float h0;
    public Paint i;
    public AnimatorSet i0;
    public TextPaint j;
    public final long j0;
    public Paint k;
    public final long k0;
    public Paint l;
    public float l0;
    public int m;
    public b m0;
    public int n;
    public int n0;
    public int o;
    public boolean o0;
    public float p;
    public boolean p0;
    public int q;
    public boolean q0;
    public int r;
    public VelocityTracker r0;
    public int s;
    public int s0;
    public int t;
    public boolean t0;
    public float u;
    public boolean u0;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* loaded from: classes10.dex */
    public interface a {
        void B(int i, boolean z);

        void S(int i);

        void d();

        boolean f();
    }

    /* loaded from: classes10.dex */
    public class b extends Animation {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f15158a;

        public b(boolean z) {
            this.f15158a = z;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            RuleScrollerView ruleScrollerView = RuleScrollerView.this;
            Paint paint = ruleScrollerView.i;
            if (!this.f15158a) {
                f = 1.0f - f;
            }
            paint.setAlpha((int) (f * 0.3f * 255.0f));
            ruleScrollerView.invalidate();
        }
    }

    /* loaded from: classes10.dex */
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
            ruleScrollerView.h.setAlpha((int) (0.5f * f2));
            ruleScrollerView.j.setAlpha(Math.min(i, (int) AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP));
            ruleScrollerView.e.setAlpha((int) (f2 * 0.8f));
            ruleScrollerView.invalidate();
        }
    }

    /* loaded from: classes10.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public volatile boolean f15160a = false;
        public volatile boolean b = false;
        public final tfm c = new tfm();

        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f15160a = true;
            this.b = false;
            if (!RuleScrollerView.this.R.isCOUIFinished() && !RuleScrollerView.this.l()) {
                RuleScrollerView.this.invalidate();
                if (this.f15160a) {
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
            } else if (RuleScrollerView.this.R.isCOUIFinished()) {
                RuleScrollerView ruleScrollerView3 = RuleScrollerView.this;
                ruleScrollerView3.removeCallbacks(this);
                ruleScrollerView3.R.abortAnimation();
            }
            this.f15160a = false;
        }
    }

    public RuleScrollerView(Context context) {
        this(context, null);
    }

    private int getScrollDistance() {
        int i;
        int scrollPositionByOrientation = getScrollPositionByOrientation();
        if (j()) {
            i = this.Q - scrollPositionByOrientation;
        } else {
            i = scrollPositionByOrientation;
        }
        this.s0 = i;
        return ((Integer) tgc.f(Integer.valueOf(scrollPositionByOrientation), 0, Integer.valueOf(this.Q))).intValue();
    }

    private int getScrollPositionByOrientation() {
        if (k()) {
            return getScrollY();
        }
        return getScrollX();
    }

    private void setPaintAlpha(float f) {
        this.f.setAlpha((int) (255.0f * f));
        this.e.setAlpha((int) (204.0f * f));
        this.j.setAlpha((int) (140.0f * f));
        this.h.setAlpha((int) (f * 127.5f));
    }

    public final boolean a() {
        a aVar = this.O;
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.RuleScrollerView.b(android.graphics.Canvas):void");
    }

    public final float c(int i) {
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        int i4 = (this.t - 1) * this.q;
        if (j()) {
            i = i4 - i;
        }
        int i5 = this.q;
        if (i5 != 0) {
            i3 = i % i5;
            i2 = i / i5;
        } else {
            i3 = 0;
            i2 = 0;
        }
        int i6 = this.t;
        if (i2 == i6 - 1) {
            return (float) this.n;
        }
        if (i2 != i6 - 2 || i5 == 0) {
            if (i5 == 0) {
                return 0.0f;
            }
            if (this.d0) {
                f3 = (float) this.m;
                f = (float) i;
                f2 = (float) this.o;
            } else {
                f3 = (float) this.m;
                f = (float) i;
                f2 = this.p;
            }
            return ((f * f2) / ((float) i5)) + f3;
        } else if (this.d0) {
            return ((((float) i3) * this.u) / ((float) i5)) + ((float) ((i2 * this.o) + this.m));
        } else {
            return ((((float) i3) * this.u) / ((float) i5)) + (((float) i2) * this.p) + ((float) this.m);
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        int i;
        if (this.R.computeScrollOffset()) {
            scrollTo(this.R.getCOUICurrX(), this.R.getCOUICurrY());
            invalidate();
        } else if (a()) {
            if (k()) {
                i = this.R.getCOUICurrY();
            } else {
                i = this.R.getCOUICurrX();
            }
            int round = Math.round(c(i));
            if (this.G == round) {
                n(round);
            }
        }
        if (this.t0 && !this.R.computeScrollOffset() && !this.d0) {
            m(this.G, false);
            this.t0 = false;
        }
    }

    public final int d(int i) {
        int i2;
        float f;
        int i3;
        int i4;
        float f2 = this.p;
        int i5 = 0;
        if (f2 != 0.0f) {
            int i6 = this.m;
            i2 = (int) (((float) (i - i6)) / f2);
            f = ((float) (i - i6)) % f2;
        } else {
            f = 0.0f;
            i2 = 0;
        }
        boolean z = this.d0;
        if (z && (i4 = this.o) != 0) {
            int i7 = this.m;
            i2 = (i - i7) / i4;
            f = (float) ((i - i7) % i4);
        }
        int i8 = this.t;
        int i9 = this.q;
        int i10 = (i8 - 1) * i9;
        if (i2 == i8 - 1) {
            i5 = i10;
        } else {
            if (i2 == i8 - 2) {
                float f3 = this.u;
                if (f3 != 0.0f) {
                    i5 = Math.round(((f * ((float) i9)) / f3) + ((float) (i2 * i9)));
                }
            }
            if (z && (i3 = this.o) != 0) {
                i5 = Math.round(((f * ((float) i9)) / ((float) i3)) + ((float) (i2 * i9)));
            } else if (f2 != 0.0f) {
                i5 = Math.round(((f * ((float) i9)) / f2) + ((float) (i2 * i9)));
            }
        }
        if (j()) {
            return i10 - i5;
        }
        return i5;
    }

    public final int e(int i) {
        if (k()) {
            return 0;
        }
        return d(i);
    }

    public final int f(int i) {
        if (k()) {
            return d(i);
        }
        return 0;
    }

    public final void g() {
        float f;
        if (this.R == null) {
            this.R = new SpringOverScroller(getContext());
        }
        if (k()) {
            f = 2.15f;
        } else {
            f = 3.2f;
        }
        this.R.setSpringBackTensionMultiple(f);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return getTopFadingEdgeStrength();
    }

    public int getCurrentValue() {
        return this.G;
    }

    public int getEndValue() {
        return this.n;
    }

    public float getHighPrecisionValue() {
        return c(getScrollDistance());
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (k() || !isHorizontalFadingEdgeEnabled()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public int getMinPrecise() {
        return this.o;
    }

    public float getMinScaleValue() {
        return this.p;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        return getLeftFadingEdgeStrength();
    }

    public int getScaleLineAlignment() {
        return this.f0;
    }

    public int getScrollerIndex() {
        return this.s0 / this.q;
    }

    public int getStartValue() {
        return this.m;
    }

    public int getTextColor() {
        return this.c0;
    }

    public float getTextSize() {
        return this.C;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (!k() || !isVerticalFadingEdgeEnabled()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public int getWholeMinSpaceNumber() {
        return this.D;
    }

    public int getWholePaintColor() {
        return this.U;
    }

    public final void h() {
        int i;
        int i2;
        if (this.P) {
            int i3 = this.n - this.m;
            if (!this.d0 || (i2 = this.o) == 0) {
                float f = this.p;
                if (f != 0.0f) {
                    float f2 = (float) i3;
                    this.u = f2 % f;
                    int round = Math.round(f2 / f) + 1;
                    this.t = round;
                    float f3 = this.u;
                    if (f3 != 0.0f) {
                        round++;
                    }
                    this.t = round;
                    if (f3 == 0.0f) {
                        f3 = this.p;
                    }
                    this.u = f3;
                }
            } else {
                float f4 = (float) (i3 % i2);
                this.u = f4;
                int i4 = (i3 / i2) + 1;
                this.t = i4;
                if (f4 != 0.0f) {
                    i4++;
                }
                this.t = i4;
                if (f4 == 0.0f) {
                    f4 = (float) i2;
                }
                this.u = f4;
            }
            if (k()) {
                i = this.s;
            } else {
                i = this.r;
            }
            this.B = i / 2;
            this.Q = (this.t - 1) * this.q;
            this.P = false;
        }
    }

    public final boolean i() {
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
        if (scrollPositionByOrientation <= 0 || scrollPositionByOrientation <= this.Q) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        boolean z;
        if (getLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z || k()) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        if (this.A == 1) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        int i;
        int i2;
        int i3;
        int i4;
        if (!i()) {
            return false;
        }
        int scrollX = getScrollX();
        int i5 = this.Q;
        if (k()) {
            i3 = getScrollY();
            i4 = 0;
            i2 = 0;
            i = this.Q;
        } else {
            i4 = scrollX;
            i3 = 0;
            i = 0;
            i2 = i5;
        }
        boolean springBack = this.R.springBack(i4, i3, 0, i2, 0, i);
        if (springBack) {
            invalidate();
        }
        return springBack;
    }

    public final void m(int i, boolean z) {
        long j;
        int e = e(i);
        int f = f(i);
        AnimatorSet animatorSet = this.i0;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.i0.end();
            this.i0 = null;
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "scrollX", e);
        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(this, "scrollY", f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.i0 = animatorSet2;
        if (z) {
            j = 50;
        } else {
            j = this.j0;
        }
        animatorSet2.setDuration(j);
        this.i0.setInterpolator(this.c);
        this.i0.playTogether(ofInt, ofInt2);
        this.i0.start();
    }

    public final void n(int i) {
        a aVar = this.O;
        if (aVar != null) {
            aVar.S(((Integer) tgc.f(Integer.valueOf(i), Integer.valueOf(this.m), Integer.valueOf(this.n))).intValue());
        }
    }

    public final void o(int i, boolean z) {
        a aVar = this.O;
        if (aVar != null) {
            aVar.B(((Integer) tgc.f(Integer.valueOf(i), Integer.valueOf(this.m), Integer.valueOf(this.n))).intValue(), z);
            this.T = true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x0272  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0283  */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r33) {
        /*
        // Method dump skipped, instructions count: 661
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.RuleScrollerView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!(getWidth() == this.r && getHeight() == this.s)) {
            this.r = getWidth();
            this.s = getHeight();
            this.P = true;
        }
        if (z) {
            this.T = false;
            scrollTo(e(this.G), f(this.G));
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        int i5;
        boolean z;
        super.onScrollChanged(i, i2, i3, i4);
        AnimatorSet animatorSet = this.i0;
        if (animatorSet == null || !animatorSet.isRunning()) {
            if (k()) {
                i5 = i2;
            } else {
                i5 = i;
            }
            int round = Math.round(c(i5));
            if (this.H || round != this.G) {
                this.G = round;
                if (j()) {
                    this.s0 = Math.round(((float) ((this.n - this.G) * this.q)) / this.p);
                } else {
                    this.s0 = Math.round(((float) ((this.G - this.m) * this.q)) / this.p);
                }
                o(this.G, this.T);
                if (!k() ? this.R.getCOUIFinalX() != i : this.R.getCOUIFinalY() != i2) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    p();
                    if (this.d0) {
                        m(this.G, false);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0031, code lost:
        if (r0 != 3) goto L_0x0139;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
        // Method dump skipped, instructions count: 314
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.RuleScrollerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        if (this.R != null) {
            d dVar = this.d;
            RuleScrollerView ruleScrollerView = RuleScrollerView.this;
            ruleScrollerView.removeCallbacks(dVar);
            ruleScrollerView.R.abortAnimation();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(boolean r4) {
        /*
            r3 = this;
            com.oplus.gallery.photoeditor.widget.RuleScrollerView$b r0 = r3.m0
            if (r0 != 0) goto L_0x0005
            goto L_0x000c
        L_0x0005:
            boolean r1 = r0.f15158a
            if (r1 == r4) goto L_0x000e
            r0.cancel()
        L_0x000c:
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 == 0) goto L_0x0029
            com.oplus.gallery.photoeditor.widget.RuleScrollerView$b r0 = new com.oplus.gallery.photoeditor.widget.RuleScrollerView$b
            r0.<init>(r4)
            r3.m0 = r0
            long r1 = r3.k0
            r0.setDuration(r1)
            com.oplus.gallery.photoeditor.widget.RuleScrollerView$b r4 = r3.m0
            android.view.animation.PathInterpolator r0 = r3.b
            r4.setInterpolator(r0)
            com.oplus.gallery.photoeditor.widget.RuleScrollerView$b r4 = r3.m0
            r3.startAnimation(r4)
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.RuleScrollerView.q(boolean):void");
    }

    public final void r() {
        c cVar = this.f15157a;
        cVar.setDuration(430);
        startAnimation(cVar);
        if (j()) {
            this.s0 = Math.round(((float) ((this.n - this.G) * this.q)) / this.p);
        } else {
            this.s0 = Math.round(((float) ((this.G - this.m) * this.q)) / this.p);
        }
    }

    public void setCurrentValue(int i) {
        if (this.G != i || this.P) {
            this.G = i;
            if (i > this.n) {
                this.G = this.m;
            }
            invalidate();
            h();
            int e = e(this.G);
            int f = f(this.G);
            this.T = false;
            AnimatorSet animatorSet = this.i0;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.i0.cancel();
            }
            scrollTo(e, f);
        }
    }

    public void setDefaultIndex(int i) {
        boolean z;
        if (this.g0 != i) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        this.g0 = i;
        if (this.d0) {
            this.h0 = (float) i;
            return;
        }
        int i2 = this.n;
        int i3 = this.m;
        this.h0 = (float) ((((i2 - i3) * i) / (this.t - 1)) + i3);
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
        this.o0 = z;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        float f;
        clearAnimation();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        setPaintAlpha(f);
        this.o0 = z;
        if (!z) {
            setCurrentValue((int) this.h0);
            p();
        }
        super.setEnabled(z);
    }

    public void setEndValue(int i) {
        boolean z;
        if (this.n != i) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        this.n = i;
        if (z) {
            h();
        }
        invalidate();
    }

    public void setMinPrecise(int i) {
        boolean z;
        if (this.o != i) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        this.o = i;
        invalidate();
    }

    public void setMinPrecisePixel(int i) {
        boolean z;
        if (this.q != i) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        this.q = i;
        invalidate();
    }

    public void setMinScaleValue(float f) {
        boolean z;
        if (this.p != f) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        this.p = f;
    }

    public void setNeedHighPrecision(boolean z) {
        this.H = z;
    }

    public void setOnSelectValueChangeListener(a aVar) {
        this.O = aVar;
    }

    public void setOrientation(int i) {
        boolean z;
        int i2;
        if (this.A != i) {
            if ((!k() || !isVerticalFadingEdgeEnabled()) && (!(!k()) || !isHorizontalFadingEdgeEnabled())) {
                z = false;
            } else {
                z = true;
            }
            this.A = i;
            if (z) {
                if (k()) {
                    setVerticalFadingEdgeEnabled(true);
                    setHorizontalFadingEdgeEnabled(false);
                } else {
                    setVerticalFadingEdgeEnabled(false);
                    setHorizontalFadingEdgeEnabled(true);
                }
            }
            h();
            Context context = getContext();
            if (context != null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                if (k()) {
                    i2 = displayMetrics.heightPixels;
                } else {
                    i2 = displayMetrics.widthPixels;
                }
                this.n0 = i2;
            }
            g();
            requestLayout();
        }
    }

    public void setScaleLineAlignment(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            invalidate();
        }
    }

    public void setStartValue(int i) {
        boolean z;
        if (this.m != i) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        this.m = i;
        if (z) {
            h();
        }
        invalidate();
    }

    public void setTextColor(int i) {
        this.c0 = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.C = f;
        this.j.setTextSize(f);
        this.j.ascent();
        this.j.descent();
        this.j.ascent();
        invalidate();
    }

    public void setWholeMinSpaceNumber(int i) {
        boolean z;
        if (this.D != i) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        this.D = i;
        invalidate();
    }

    public void setWholePaintColor(int i) {
        this.U = i;
        invalidate();
    }

    public RuleScrollerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RuleScrollerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15157a = new c();
        this.b = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        this.c = new PathInterpolator(0.3f, 0.0f, 0.0f, 1.0f);
        this.d = new d();
        this.A = 0;
        this.G = Integer.MIN_VALUE;
        this.H = false;
        this.P = true;
        this.T = true;
        this.d0 = false;
        int b2 = vzl.b(getContext());
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = Integer.MIN_VALUE;
        this.h0 = 0.0f;
        this.j0 = 300;
        this.k0 = 180;
        this.o0 = true;
        this.p0 = false;
        this.q0 = false;
        this.r0 = null;
        this.s0 = -1;
        this.t0 = false;
        this.u0 = false;
        Resources resources = getResources();
        this.m = resources.getInteger(R$integer.picture3d_rule_scroller_view_default_start_value);
        resources.getDimensionPixelSize(R$dimen.picture3d_rule_scroller_view_text_margin_top);
        this.n = resources.getInteger(R$integer.picture3d_rule_scroller_view_default_end_value);
        this.q = resources.getDimensionPixelSize(R$dimen.picture3d_rule_scroller_view_default_min_precise_width_value);
        this.o = resources.getInteger(R$integer.picture3d_rule_scroller_view_default_min_precise_value);
        TypedValue typedValue = new TypedValue();
        resources.getValue(R$dimen.picture3d_rule_scroller_view_min_scale_value, typedValue, true);
        float f = typedValue.getFloat();
        this.p = f;
        if (f == 0.0f) {
            this.p = 1.0f;
        }
        if (this.d0) {
            this.v = resources.getDimensionPixelSize(R$dimen.picture3d_rule_scroller_view_portrait_blur_line_width);
        } else {
            this.v = resources.getDimensionPixelSize(R$dimen.picture3d_rule_scroller_view_default_line_width);
        }
        this.C = a65.g((float) resources.getDimensionPixelSize(R$dimen.picture3d_rule_scroller_view_default_text_size), resources.getConfiguration().fontScale, 2);
        this.U = resources.getColor(R$color.picture3d_rule_scroller_view_whole_line_color, null);
        this.V = resources.getColor(R$color.picture3d_rule_scroller_view_line_color, null);
        this.c0 = resources.getColor(R$color.picture3d_rule_scroller_view_text_color, null);
        this.W = resources.getColor(R$color.picture3d_rule_scroller_view_frame_color, null);
        this.a0 = resources.getColor(R$color.picture3d_rule_scroller_view_whole_frame_color, null);
        this.D = resources.getInteger(R$integer.picture3d_rule_scroller_view_default_whole_space_number);
        this.E = resources.getDimensionPixelSize(R$dimen.picture3d_editor_rule_margin_bottom);
        this.F = (float) getResources().getDimensionPixelSize(R$dimen.picture3d_editor_rule_frame_width);
        resources.getDimensionPixelSize(R$dimen.picture3d_editor_rule_point_margin_bottom);
        this.b0 = getResources().getColor(R$color.picture3d_rule_scroller_view_shadow_color, null);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.picture3d_RuleScrollerView);
            this.m = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_startValue, this.m);
            this.n = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_endValue, this.n);
            this.G = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_currentValue, this.G);
            this.o = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_minPreciseValue, this.o);
            this.p = obtainStyledAttributes.getFloat(R$styleable.picture3d_RuleScrollerView_minScaleValue, this.p);
            this.D = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_wholeMinSpaceNumber, this.D);
            this.q = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RuleScrollerView_minPreciseLength, this.q);
            this.U = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_wholeLineColor, this.U);
            this.y = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RuleScrollerView_pointTop, this.y);
            this.l0 = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RuleScrollerView_pointRadius, 0);
            this.V = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_lineColor, this.V);
            this.d0 = obtainStyledAttributes.getBoolean(R$styleable.picture3d_RuleScrollerView_isUnevenScales, this.d0);
            this.e0 = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_interval, this.e0);
            float dimension = obtainStyledAttributes.getDimension(R$styleable.picture3d_RuleScrollerView_textSize, -1.0f);
            if (dimension >= 0.0f) {
                this.C = a65.g(dimension, context.getResources().getConfiguration().fontScale, 2);
            }
            this.c0 = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_textColor, this.c0);
            this.w = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RuleScrollerView_lineHeight, 0);
            this.x = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RuleScrollerView_maxLineHeight, 0);
            this.z = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RuleScrollerView_indicatorHeight, 0);
            Context context2 = getContext();
            if (context2 != null) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                this.n0 = k() ? displayMetrics.heightPixels : displayMetrics.widthPixels;
            }
            setOrientation(obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_rule_orientation, 0));
            obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture3d_RuleScrollerView_floatingTextMargin, 0);
            obtainStyledAttributes.getString(R$styleable.picture3d_RuleScrollerView_unitText);
            this.f0 = obtainStyledAttributes.getInt(R$styleable.picture3d_RuleScrollerView_photoScaleLineAlignment, 0);
            obtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.e = paint;
        paint.setColor(this.U);
        this.e.setAlpha(EventType.SCENE_MODE_CAMERA);
        this.e.setShadowLayer(12.0f, 0.0f, 0.0f, this.b0);
        Paint paint2 = new Paint();
        this.f = paint2;
        paint2.setColor(this.U);
        this.f.setAlpha(255);
        this.f.setShadowLayer(12.0f, 0.0f, 0.0f, this.b0);
        Paint paint3 = new Paint();
        this.g = paint3;
        paint3.setAlpha(255);
        this.g.setShadowLayer(12.0f, 0.0f, 0.0f, this.b0);
        this.g.setColor(b2);
        this.g.setStyle(Paint.Style.FILL_AND_STROKE);
        this.g.setStrokeWidth((float) ResourceUtils.a(getContext(), 0.66f));
        Paint paint4 = new Paint();
        this.h = paint4;
        paint4.setColor(this.V);
        this.h.setAlpha(127);
        this.h.setShadowLayer(12.0f, 0.0f, 0.0f, this.b0);
        Paint paint5 = new Paint();
        this.l = paint5;
        paint5.setColor(this.W);
        this.l.setAlpha(25);
        this.l.setStyle(Paint.Style.STROKE);
        this.l.setStrokeWidth(this.F);
        Paint paint6 = new Paint();
        this.k = paint6;
        paint6.setColor(this.a0);
        this.k.setAlpha(51);
        this.k.setStyle(Paint.Style.STROKE);
        this.k.setStrokeWidth(this.F);
        Paint paint7 = new Paint();
        this.i = paint7;
        paint7.setColor(this.V);
        this.i.setAlpha(76);
        this.i.setShadowLayer(12.0f, 0.0f, 0.0f, this.b0);
        TextPaint textPaint = new TextPaint(1);
        this.j = textPaint;
        textPaint.setTypeface((Typeface) c2n.e.getValue());
        this.j.setColor(this.c0);
        this.j.setStyle(Paint.Style.FILL);
        this.j.setTextSize(this.C);
        this.j.setTextAlign(Paint.Align.CENTER);
        this.j.setAlpha(AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP);
        this.j.setShadowLayer(12.0f, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
        this.j.ascent();
        this.j.descent();
        this.j.ascent();
        g();
        if (this.S == null) {
            GestureDetector gestureDetector = new GestureDetector(getContext(), new e(this));
            this.S = gestureDetector;
            gestureDetector.setIsLongpressEnabled(false);
        }
        if (this.G == Integer.MIN_VALUE) {
            this.G = this.m;
        }
        setCurrentValue(this.G);
        h();
    }
}
