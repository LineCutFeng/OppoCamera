package com.oplus.supertext.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.aiunit.vision.dya;
import com.oplus.aiunit.vision.eya;
import com.oplus.aiunit.vision.ijl;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.uii;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.supertext.core.view.SuperTextScaleImageView;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextScaleImageView.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0004%&'(B\u0011\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!B\u0019\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b \u0010$J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0006\u0010\u0018\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0012J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¨\u0006)"}, d2 = {"Lcom/oplus/supertext/core/view/SuperTextScaleImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lcom/oplus/aiunit/vision/eya;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "setImageDrawable", "Landroid/widget/ImageView$ScaleType;", MasterWatermarkJsonReader.ElementContentChild.SCALE_TYPE, "setScaleType", "Landroid/graphics/Matrix;", "matrix", "setImageMatrix", "", "maxScale", "setMaxScaleSize", "minScale", "setMinScaleSize", "", "notTouch", "setNotResponseTouch", "Lcom/oplus/aiunit/vision/dya;", "imageStatusListener", "setImageStatusListener", "getCurrentScale", "scrollEnable", "setScrollEnableWhenNotScale", "Landroid/graphics/RectF;", "newMapImageViewRect", "setImageMatrixWithRect", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "ostatic_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSuperTextScaleImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextScaleImageView.kt\ncom/oplus/supertext/core/view/SuperTextScaleImageView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,695:1\n1#2:696\n*E\n"})
/* loaded from: classes5.dex */
public final class SuperTextScaleImageView extends AppCompatImageView implements eya {
    public static final /* synthetic */ int B = 0;
    public final DecimalFormat A;
    public ValueAnimator f;
    public dya w;
    public boolean x;
    public final DecimalFormat z;

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f16012a = new Matrix();
    public final OverScroller b = new OverScroller(getContext());
    public final GestureDetector c = new GestureDetector(getContext(), new b());
    public final ScaleGestureDetector d = new ScaleGestureDetector(getContext(), new c());
    public final d e = new d();
    public boolean g = true;
    public final PointF h = new PointF();
    public final PointF i = new PointF();
    public final PointF j = new PointF();
    public final Point k = new Point();
    public final RectF l = new RectF();
    public final RectF m = new RectF();
    public final RectF n = new RectF();
    public final RectF o = new RectF();
    public final RectF p = new RectF();
    public float q = 1.0f;
    public boolean r = true;
    public float s = 1.0f;
    public float t = 1.0f;
    public float u = 4.0f;
    public float v = 0.7f;
    public boolean y = true;

    /* compiled from: SuperTextScaleImageView.kt */
    @SourceDebugExtension({"SMAP\nSuperTextScaleImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextScaleImageView.kt\ncom/oplus/supertext/core/view/SuperTextScaleImageView$AutoScaleEvaluator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,695:1\n1#2:696\n*E\n"})
    /* loaded from: classes5.dex */
    public final class a implements TypeEvaluator<RectF> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
        @Override // android.animation.TypeEvaluator
        public final RectF evaluate(float f, RectF rectF, RectF rectF2) {
            RectF rectF3 = rectF;
            RectF rectF4 = rectF2;
            SuperTextScaleImageView superTextScaleImageView = SuperTextScaleImageView.this;
            if (rectF3 == null || rectF4 == null) {
                RectF rectF5 = superTextScaleImageView.l;
                rectF5.set(0.0f, 0.0f, 0.0f, 0.0f);
                return rectF5;
            }
            RectF rectF6 = superTextScaleImageView.l;
            float f2 = rectF3.left;
            float a2 = kw5.a(rectF4.left, f2, f, f2);
            float f3 = rectF3.top;
            float a3 = kw5.a(rectF4.top, f3, f, f3);
            float f4 = rectF3.right;
            float a4 = kw5.a(rectF4.right, f4, f, f4);
            float f5 = rectF3.bottom;
            rectF6.set(a2, a3, a4, ((rectF4.bottom - f5) * f) + f5);
            SuperTextScaleImageView.e(rectF6, superTextScaleImageView.A);
            return rectF6;
        }
    }

    /* compiled from: SuperTextScaleImageView.kt */
    /* loaded from: classes5.dex */
    public final class b extends GestureDetector.SimpleOnGestureListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            SuperTextScaleImageView superTextScaleImageView = SuperTextScaleImageView.this;
            float f = superTextScaleImageView.s;
            if (f == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                superTextScaleImageView.i(true);
            } else if (f >= superTextScaleImageView.u) {
                return false;
            } else {
                superTextScaleImageView.g(motionEvent.getX(), motionEvent.getY());
                superTextScaleImageView.d(Math.min(superTextScaleImageView.s + 1.5f, superTextScaleImageView.u));
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            return true;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
            if (r4 != false) goto L_0x0144;
         */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onFling(android.view.MotionEvent r22, android.view.MotionEvent r23, float r24, float r25) {
            /*
            // Method dump skipped, instructions count: 329
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.supertext.core.view.SuperTextScaleImageView.b.onFling(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
            if (r1 != false) goto L_0x0032;
         */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
            /*
                r5 = this;
                java.lang.String r0 = "e1"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = "e2"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                com.oplus.supertext.core.view.SuperTextScaleImageView r0 = com.oplus.supertext.core.view.SuperTextScaleImageView.this
                boolean r1 = r0.g
                if (r1 == 0) goto L_0x0032
                boolean r1 = r0.y
                r2 = 1
                if (r1 != 0) goto L_0x0023
                float r1 = r0.s
                r3 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L_0x001f
                r1 = r2
                goto L_0x0020
            L_0x001f:
                r1 = 0
            L_0x0020:
                if (r1 == 0) goto L_0x0023
                goto L_0x0032
            L_0x0023:
                android.graphics.Matrix r1 = r0.f16012a
                float r3 = -r8
                float r4 = -r9
                r1.postTranslate(r3, r4)
                r0.k(r1, r2)
                boolean r5 = super.onScroll(r6, r7, r8, r9)
                return r5
            L_0x0032:
                boolean r5 = super.onScroll(r6, r7, r8, r9)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.supertext.core.view.SuperTextScaleImageView.b.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            dya dya;
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            SuperTextScaleImageView superTextScaleImageView = SuperTextScaleImageView.this;
            if (superTextScaleImageView.g && (dya = superTextScaleImageView.w) != null) {
                dya.b();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* compiled from: SuperTextScaleImageView.kt */
    /* loaded from: classes5.dex */
    public final class c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            Intrinsics.checkNotNullParameter(scaleGestureDetector, "detector");
            float currentSpan = scaleGestureDetector.getCurrentSpan();
            d dVar = SuperTextScaleImageView.this.e;
            float f = currentSpan - dVar.f16016a;
            SuperTextScaleImageView superTextScaleImageView = SuperTextScaleImageView.this;
            float max = f / Math.max(superTextScaleImageView.m.width(), superTextScaleImageView.m.height());
            if (max > 0.0f) {
                max *= 2.0f;
            }
            float f2 = max + 1.0f;
            dVar.b = f2;
            if (f2 >= 0.0f && (superTextScaleImageView.s > superTextScaleImageView.v || f2 > 1.0f)) {
                Matrix matrix = dVar.d;
                matrix.set(dVar.c);
                float f3 = dVar.b;
                PointF pointF = superTextScaleImageView.j;
                matrix.preScale(f3, f3, pointF.x, pointF.y);
                Matrix matrix2 = superTextScaleImageView.f16012a;
                matrix2.set(matrix);
                superTextScaleImageView.k(matrix2, true);
            }
            return super.onScale(scaleGestureDetector);
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            Intrinsics.checkNotNullParameter(scaleGestureDetector, "detector");
            float currentSpan = scaleGestureDetector.getCurrentSpan();
            d dVar = SuperTextScaleImageView.this.e;
            dVar.f16016a = currentSpan;
            dVar.c.set(SuperTextScaleImageView.this.f16012a);
            return super.onScaleBegin(scaleGestureDetector);
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            Intrinsics.checkNotNullParameter(scaleGestureDetector, "detector");
            scaleGestureDetector.getCurrentSpan();
            SuperTextScaleImageView.this.e.getClass();
        }
    }

    /* compiled from: SuperTextScaleImageView.kt */
    /* loaded from: classes5.dex */
    public final class d {

        /* renamed from: a  reason: collision with root package name */
        public float f16016a;
        public float b;
        public final Matrix c = new Matrix();
        public final Matrix d = new Matrix();

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }
    }

    /* compiled from: SuperTextScaleImageView.kt */
    /* loaded from: classes5.dex */
    public static final class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SuperTextScaleImageView f16017a;

        public e(SuperTextScaleImageView superTextScaleImageView) {
            this.f16017a = superTextScaleImageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            int i = SuperTextScaleImageView.B;
            this.f16017a.i(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            int i = SuperTextScaleImageView.B;
            this.f16017a.i(false);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SuperTextScaleImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleType(ImageView.ScaleType.MATRIX);
        DecimalFormat decimalFormat = new DecimalFormat("#");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        this.z = decimalFormat;
        DecimalFormat decimalFormat2 = new DecimalFormat("#.#");
        decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
        this.A = decimalFormat2;
    }

    public static void c(SuperTextScaleImageView superTextScaleImageView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(superTextScaleImageView, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.RectF");
        superTextScaleImageView.setImageMatrixWithRect((RectF) animatedValue);
    }

    public static void e(RectF rectF, DecimalFormat decimalFormat) {
        rectF.left = f(rectF.left, decimalFormat);
        rectF.top = f(rectF.top, decimalFormat);
        rectF.right = f(rectF.right, decimalFormat);
        rectF.bottom = f(rectF.bottom, decimalFormat);
    }

    public static float f(float f, DecimalFormat decimalFormat) {
        try {
            String format = decimalFormat.format(Float.valueOf(f));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return Float.parseFloat(format);
        } catch (NumberFormatException unused) {
            return f;
        }
    }

    private final void setImageMatrixWithRect(RectF rectF) {
        float centerX = rectF.centerX();
        RectF rectF2 = this.n;
        float centerX2 = centerX - rectF2.centerX();
        float centerY = rectF.centerY() - rectF2.centerY();
        Matrix matrix = this.f16012a;
        matrix.postTranslate(centerX2, centerY);
        if (!Intrinsics.areEqual(rectF, rectF2)) {
            float width = rectF.width() / rectF2.width();
            matrix.postScale(width, width, rectF2.centerX(), rectF2.centerY());
        }
        k(matrix, true);
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        OverScroller overScroller = this.b;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            Point point = this.k;
            int i = currY - point.y;
            point.set(currX, currY);
            Matrix matrix = this.f16012a;
            matrix.postTranslate((float) (currX - point.x), (float) i);
            k(matrix, true);
            postInvalidate();
        }
    }

    public final void d(float f) {
        boolean z;
        float f2 = f / this.s;
        if (f2 == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF = this.n;
            float centerX = rectF.centerX();
            RectF rectF2 = this.m;
            float centerX2 = centerX - rectF2.centerX();
            DecimalFormat decimalFormat = this.A;
            float f3 = f(centerX2, decimalFormat);
            float f4 = f(rectF.centerY() - rectF2.centerY(), decimalFormat);
            float f5 = this.s;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
            ofFloat.setDuration(300L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(f5, f3, f4) { // from class: com.oplus.aiunit.vision.hjl
                public final /* synthetic */ float b;
                public final /* synthetic */ float c;
                public final /* synthetic */ float d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i = SuperTextScaleImageView.B;
                    SuperTextScaleImageView superTextScaleImageView = SuperTextScaleImageView.this;
                    Intrinsics.checkNotNullParameter(superTextScaleImageView, "this$0");
                    Intrinsics.checkNotNullParameter(valueAnimator, "_value");
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float floatValue = ((Float) animatedValue).floatValue();
                    superTextScaleImageView.j();
                    Matrix matrix = superTextScaleImageView.f16012a;
                    RectF rectF3 = superTextScaleImageView.o;
                    float centerX3 = rectF3.centerX();
                    float centerY = rectF3.centerY();
                    float f6 = this.b;
                    matrix.preScale(f6, f6, centerX3, centerY);
                    matrix.postTranslate(this.c, this.d);
                    PointF pointF = superTextScaleImageView.j;
                    matrix.preScale(floatValue, floatValue, pointF.x, pointF.y);
                    superTextScaleImageView.k(matrix, true);
                }
            });
            ofFloat.addListener(new e(this));
            ofFloat.start();
            this.f = ofFloat;
        }
    }

    public final void g(float f, float f2) {
        PointF pointF = this.j;
        RectF rectF = this.p;
        float f3 = (f - rectF.left) / this.t;
        DecimalFormat decimalFormat = this.A;
        pointF.set(f(f3, decimalFormat), f((f2 - rectF.top) / this.t, decimalFormat));
    }

    public final float getCurrentScale() {
        return this.s;
    }

    public final void h(Drawable drawable) {
        boolean z;
        if (getMeasuredWidth() != 0 || getMeasuredHeight() != 0) {
            RectF rectF = this.o;
            if (rectF.isEmpty()) {
                RectF rectF2 = this.m;
                rectF2.set(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight());
                rectF.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
                float width = rectF2.width() / rectF.width();
                float min = Math.min(width, rectF2.height() / rectF.height());
                this.q = min;
                if (min == width) {
                    z = true;
                } else {
                    z = false;
                }
                this.r = z;
                j();
                k(this.f16012a, true);
            }
        }
    }

    public final void i(boolean z) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            RectF rectF = this.n;
            RectF rectF2 = new RectF(rectF);
            RectF rectF3 = new RectF(rectF);
            RectF rectF4 = this.m;
            if (z) {
                rectF3.set(rectF4);
            } else {
                float f = this.s;
                float f2 = this.u;
                if (f > f2) {
                    d(f2);
                    return;
                }
                if (rectF.width() > rectF4.width() || rectF.height() > rectF4.height()) {
                    if (rectF3.left > 0.0f) {
                        rectF3.offsetTo(0.0f, rectF3.top);
                    }
                    if (rectF3.top > 0.0f) {
                        rectF3.offsetTo(rectF3.left, 0.0f);
                    }
                    if (rectF3.right < rectF4.right) {
                        rectF3.offsetTo(rectF4.width() - rectF3.width(), rectF3.top);
                    }
                    if (rectF3.bottom < rectF4.bottom) {
                        rectF3.offsetTo(rectF3.left, rectF4.height() - rectF3.height());
                    }
                    RectF rectF5 = this.p;
                    if (rectF5.height() < rectF4.height()) {
                        float height = rectF4.height() - rectF5.height();
                        float f3 = (float) 2;
                        rectF3.offsetTo(rectF3.left, ((-(rectF.height() - rectF5.height())) / f3) + (height / f3));
                    } else {
                        float height2 = (rectF.height() - rectF5.height()) / ((float) 2);
                        if (rectF5.top > rectF4.top) {
                            rectF3.offsetTo(rectF3.left, -height2);
                        } else if (rectF5.bottom < rectF4.bottom) {
                            rectF3.offsetTo(rectF3.left, (rectF4.height() - rectF.height()) + height2);
                        }
                    }
                    if (rectF5.width() < rectF4.width()) {
                        float width = rectF4.width() - rectF5.width();
                        float f4 = (float) 2;
                        rectF3.offsetTo(((-(rectF.width() - rectF5.width())) / f4) + (width / f4), rectF3.top);
                    } else {
                        float width2 = (rectF.width() - rectF5.width()) / ((float) 2);
                        if (rectF5.left > rectF4.left) {
                            rectF3.offsetTo(-width2, rectF3.top);
                        } else if (rectF5.right < rectF4.right) {
                            rectF3.offsetTo((rectF4.width() - rectF.width()) + width2, rectF3.top);
                        }
                    }
                } else {
                    rectF3.set(rectF4);
                }
                DecimalFormat decimalFormat = this.z;
                e(rectF2, decimalFormat);
                e(rectF3, decimalFormat);
                if (Intrinsics.areEqual(rectF2, rectF3)) {
                    return;
                }
            }
            ValueAnimator ofObject = ValueAnimator.ofObject(new a(), rectF2, rectF3);
            ofObject.setDuration(300L);
            ofObject.addUpdateListener(new uii(this, 5));
            ofObject.start();
            this.f = ofObject;
        }
    }

    public final void j() {
        Matrix matrix = this.f16012a;
        matrix.reset();
        float f = this.q;
        RectF rectF = this.o;
        matrix.setScale(f, f, rectF.centerX(), rectF.centerY());
        RectF rectF2 = this.m;
        matrix.postTranslate(rectF2.centerX() - rectF.centerX(), rectF2.centerY() - rectF.centerY());
    }

    public final void k(Matrix matrix, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF rectF = this.p;
        RectF rectF2 = this.o;
        matrix.mapRect(rectF, rectF2);
        DecimalFormat decimalFormat = this.A;
        e(rectF, decimalFormat);
        if (this.r) {
            f = rectF.width();
            f2 = rectF2.width();
        } else {
            f = rectF.height();
            f2 = rectF2.height();
        }
        this.t = f / f2;
        boolean z2 = this.r;
        RectF rectF3 = this.m;
        if (z2) {
            f4 = rectF.width();
            f3 = rectF3.width();
        } else {
            f4 = rectF.height();
            f3 = rectF3.height();
        }
        float f7 = f4 / f3;
        this.s = f7;
        if (((double) Math.abs(f7 - 1.0f)) < 0.001d) {
            this.s = 1.0f;
        }
        if (!z || this.s >= this.v) {
            float centerX = rectF.centerX() - rectF3.centerX();
            float centerY = rectF.centerY() - rectF3.centerY();
            RectF rectF4 = this.n;
            rectF4.set(rectF3);
            rectF4.offset(centerX, centerY);
            float f8 = (float) 2;
            rectF4.inset((rectF3.width() * (-(this.s - 1.0f))) / f8, (rectF3.height() * (-(this.s - 1.0f))) / f8);
            e(rectF4, decimalFormat);
            setImageMatrix(matrix);
            return;
        }
        if (this.r) {
            f5 = rectF3.width() * this.v;
            f6 = rectF.width();
        } else {
            f5 = rectF3.height() * this.v;
            f6 = rectF.height();
        }
        float f9 = f5 / f6;
        PointF pointF = this.j;
        matrix.postScale(f9, f9, pointF.x, pointF.y);
        k(matrix, false);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.m.setEmpty();
        this.o.setEmpty();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            h(drawable);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (this.x) {
                return false;
            }
            int pointerCount = motionEvent.getPointerCount();
            int action = motionEvent.getAction() & 255;
            PointF pointF = this.h;
            if (action == 0) {
                ValueAnimator valueAnimator = this.f;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    return false;
                }
                if (pointerCount == 1) {
                    this.g = true;
                    pointF.set(motionEvent.getX(0), motionEvent.getY(0));
                    OverScroller overScroller = this.b;
                    if (!overScroller.isFinished()) {
                        overScroller.forceFinished(true);
                    }
                }
            } else if (action == 1) {
                post(new ijl(this, 5));
            } else if (action == 5 && pointerCount == 2) {
                this.g = false;
                PointF pointF2 = this.i;
                pointF2.set(motionEvent.getX(1), motionEvent.getY(1));
                float f = (float) 2;
                g((pointF.x + pointF2.x) / f, (pointF.y + pointF2.y) / f);
            }
            if (pointerCount == 1) {
                return this.c.onTouchEvent(motionEvent);
            }
            if (pointerCount == 2) {
                return this.d.onTouchEvent(motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.m.setEmpty();
        this.o.setEmpty();
        if (drawable != null) {
            h(drawable);
        }
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        dya dya = this.w;
        if (!(dya == null || matrix == null)) {
            dya.a(matrix);
        }
        super.setImageMatrix(matrix);
    }

    @Override // com.oplus.aiunit.vision.eya
    public void setImageStatusListener(dya dya) {
        Intrinsics.checkNotNullParameter(dya, "imageStatusListener");
        this.w = dya;
    }

    public final void setMaxScaleSize(float f) {
        if (f > 1.0f) {
            this.u = f;
        }
    }

    public final void setMinScaleSize(float f) {
        if (f > 0.0f && f < 1.0f) {
            this.v = f;
        }
    }

    public final void setNotResponseTouch(boolean z) {
        this.x = z;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void setScrollEnableWhenNotScale(boolean z) {
        this.y = z;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SuperTextScaleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attr");
        setScaleType(ImageView.ScaleType.MATRIX);
        DecimalFormat decimalFormat = new DecimalFormat("#");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        this.z = decimalFormat;
        DecimalFormat decimalFormat2 = new DecimalFormat("#.#");
        decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
        this.A = decimalFormat2;
    }
}
