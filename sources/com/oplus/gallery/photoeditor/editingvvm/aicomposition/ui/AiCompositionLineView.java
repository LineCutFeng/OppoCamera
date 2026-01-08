package com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.vp1;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionRule;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCompositionLineView.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/AiCompositionLineView;", "Landroid/view/View;", "Lkotlin/Pair;", "Landroid/graphics/PointF;", "getThirdPoints", "Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/bean/AiCompositionRule;", "rule", "", "setRuleType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nAiCompositionLineView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCompositionLineView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/AiCompositionLineView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,802:1\n1#2:803\n*E\n"})
/* loaded from: classes10.dex */
public final class AiCompositionLineView extends View {
    public static final PorterDuffXfermode x = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final float q;
    public float r;
    public float s;
    public final ObjectAnimator t;
    public final ObjectAnimator u;
    public final ObjectAnimator v;

    /* renamed from: a  reason: collision with root package name */
    public final Path f14729a = new Path();
    public final Path b = new Path();
    public final RectF l = new RectF();
    public final RectF m = new RectF();
    public final PointF n = new PointF();
    public final PointF o = new PointF();
    public AiCompositionRule p = AiCompositionRule.RULE_OF_THIRDS;
    public final AnimatorSet w = new AnimatorSet();

    /* compiled from: AiCompositionLineView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14730a;

        static {
            int[] iArr = new int[AiCompositionRule.values().length];
            try {
                iArr[AiCompositionRule.RULE_OF_THIRDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiCompositionRule.DIAGONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiCompositionRule.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiCompositionRule.SYMMETRIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AiCompositionRule.HORIZONTAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AiCompositionRule.VERTICAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f14730a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiCompositionLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.d = paint2;
        Paint paint3 = new Paint();
        this.e = paint3;
        Paint paint4 = new Paint();
        this.f = paint4;
        Paint paint5 = new Paint();
        this.g = paint5;
        Paint paint6 = new Paint();
        this.h = paint6;
        Paint paint7 = new Paint();
        this.i = paint7;
        Paint paint8 = new Paint();
        this.j = paint8;
        Paint paint9 = new Paint();
        this.k = paint9;
        float dimension = context.getResources().getDimension(R$dimen.photo_editor_ai_composition_line_stroke_width);
        float dimension2 = context.getResources().getDimension(R$dimen.photo_editor_ai_composition_out_stroke_width);
        this.q = dimension2;
        float dimension3 = context.getResources().getDimension(R$dimen.photo_editor_ai_composition_dashed_line_stroke_width);
        float dimension4 = getResources().getDimension(R$dimen.photo_editor_ai_composition_highlight_stroke_width);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        ofFloat.setInterpolator(new COUIEaseInterpolator());
        this.t = ofFloat;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        ofFloat2.setInterpolator(new COUIEaseInterpolator());
        this.u = ofFloat2;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, "alpha", 1.0f);
        ofFloat3.setInterpolator(new COUIEaseInterpolator());
        this.v = ofFloat3;
        setAlpha(0.0f);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        int i = R$color.photo_editor_ai_composition_out_stroke_color;
        paint.setColor(context.getColor(i));
        float f = ((float) 2) * dimension2;
        paint.setStrokeWidth(f + dimension);
        paint.setAlpha(76);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        int i2 = R$color.photo_editor_ai_composition_line_color;
        paint2.setColor(context.getColor(i2));
        paint2.setStrokeWidth(dimension);
        paint2.setAlpha(127);
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(dimension);
        PorterDuffXfermode porterDuffXfermode = x;
        paint3.setXfermode(porterDuffXfermode);
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setColor(context.getColor(i));
        paint4.setStrokeWidth(f + dimension4);
        paint4.setAlpha(76);
        paint5.setAntiAlias(true);
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setColor(context.getColor(i2));
        paint5.setStrokeWidth(dimension4);
        paint6.setAntiAlias(true);
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeWidth(dimension4);
        paint6.setXfermode(porterDuffXfermode);
        paint9.setAntiAlias(true);
        paint9.setStyle(Paint.Style.STROKE);
        paint9.setColor(context.getColor(i2));
        paint9.setStrokeWidth(dimension3);
        paint9.setAlpha(229);
        paint7.setAntiAlias(true);
        paint7.setStyle(Paint.Style.STROKE);
        paint7.setColor(context.getColor(i));
        paint7.setStrokeWidth(f + dimension3);
        paint7.setAlpha(76);
        paint8.setAntiAlias(true);
        paint8.setStyle(Paint.Style.STROKE);
        paint8.setStrokeWidth(dimension3);
        paint8.setXfermode(porterDuffXfermode);
    }

    public static void f(AiCompositionLineView aiCompositionLineView) {
        AnimatorSet animatorSet = aiCompositionLineView.w;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimator = aiCompositionLineView.t;
        objectAnimator.setDuration(200L);
        ObjectAnimator objectAnimator2 = aiCompositionLineView.v;
        objectAnimator2.setDuration(1000L);
        ObjectAnimator objectAnimator3 = aiCompositionLineView.u;
        objectAnimator3.setDuration(200L);
        animatorSet.playSequentially(objectAnimator, objectAnimator2, objectAnimator3);
        animatorSet.start();
    }

    private final Pair<PointF, PointF> getThirdPoints() {
        RectF rectF = this.l;
        float f = rectF.right;
        float f2 = rectF.top;
        float f3 = rectF.left;
        float f4 = rectF.bottom;
        double d = (double) (f3 - f);
        double d2 = (double) 2;
        double d3 = (double) (f4 - f2);
        double sqrt = Math.sqrt(Math.pow(d3, d2) + Math.pow(d, d2));
        double d4 = d / sqrt;
        double d5 = d3 / sqrt;
        double d6 = (double) f;
        double d7 = d4 * sqrt;
        double d8 = (double) 0.33333334f;
        float f5 = (float) ((d7 * d8) + d6);
        double d9 = (double) f2;
        return new Pair<>(new PointF(f5, (float) ((d5 * sqrt * d8) + d9)), new PointF((float) ((d4 * d2 * sqrt * d8) + d6), (float) ((d5 * d2 * sqrt * d8) + d9)));
    }

    public final void a() {
        Path path = this.f14729a;
        PointF pointF = this.n;
        path.moveTo(pointF.x, pointF.y);
        PointF pointF2 = this.o;
        path.lineTo(pointF2.x, pointF2.y);
        float f = pointF2.x - pointF.x;
        float f2 = pointF2.y - pointF.y;
        float sqrt = (float) Math.sqrt((double) ((f2 * f2) + (f * f)));
        float f3 = pointF.x;
        float f4 = this.q;
        float f5 = (f / sqrt) * f4;
        float f6 = (f2 / sqrt) * f4;
        Pair pair = new Pair(new PointF(f3 + f5, pointF.y + f6), new PointF(pointF2.x - f5, pointF2.y - f6));
        Path path2 = this.b;
        path2.moveTo(((PointF) pair.getFirst()).x, ((PointF) pair.getFirst()).y);
        path2.lineTo(((PointF) pair.getSecond()).x, ((PointF) pair.getSecond()).y);
    }

    public final void b(PointF pointF, float f, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f2 = pointF.x;
        float f3 = pointF.y;
        RectF rectF = this.l;
        float f4 = rectF.right;
        float a2 = kw5.a(f4, f2, f, f3);
        float f5 = rectF.left;
        float a3 = kw5.a(f5, f2, f, f3);
        float f6 = rectF.bottom;
        float a4 = vp1.a(f6, f3, f, f2);
        float f7 = rectF.top;
        float a5 = vp1.a(f7, f3, f, f2);
        boolean z7 = true;
        if (z) {
            if (a2 > f6 || f7 > a2) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                if (a4 > f4 || f5 > a4) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (z6) {
                    a2 = f6;
                    f4 = a4;
                }
                a2 = f3;
                f4 = f2;
            }
        } else {
            if (a3 > f6 || f7 > a3) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                f4 = f5;
                a2 = a3;
            } else {
                if (a5 > f4 || f5 > a5) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    f4 = a5;
                    a2 = f7;
                }
                a2 = f3;
                f4 = f2;
            }
        }
        if (f4 == f2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (a2 != f3) {
                z7 = false;
            }
            if (z7) {
                return;
            }
        }
        PointF pointF2 = this.n;
        pointF2.x = f2;
        pointF2.y = f3;
        PointF pointF3 = this.o;
        pointF3.x = f4;
        pointF3.y = a2;
        a();
    }

    public final void c(Canvas canvas, Paint paint, Paint paint2, Paint paint3) {
        canvas.drawPath(this.f14729a, paint);
        Path path = this.b;
        canvas.drawPath(path, paint2);
        canvas.drawPath(path, paint3);
    }

    public final void d(Canvas canvas, boolean z) {
        RectF rectF = this.l;
        float height = rectF.height() * 0.32179362f;
        float height2 = rectF.height() * 0.36046007f;
        float width = rectF.width() * 0.26237804f;
        float width2 = rectF.width() * 0.31393293f;
        float height3 = rectF.height() * 0.36517048f;
        float width3 = rectF.width() * 0.32103658f;
        e();
        PointF pointF = this.o;
        PointF pointF2 = this.n;
        if (z) {
            pointF2.x = rectF.centerX();
            pointF2.y = rectF.top + height3;
            pointF.x = rectF.centerX();
            pointF.y = rectF.bottom - height3;
            a();
        } else {
            pointF2.x = rectF.left + width3;
            pointF2.y = rectF.centerY();
            pointF.x = rectF.right - width3;
            pointF.y = rectF.centerY();
            a();
        }
        c(canvas, this.f, this.h, this.g);
        e();
        if (z) {
            pointF2.x = rectF.centerX();
            pointF2.y = rectF.top + height;
            pointF.x = rectF.centerX();
            pointF.y = rectF.top + height2;
            a();
            pointF2.x = rectF.centerX();
            pointF2.y = rectF.bottom - height2;
            pointF.x = rectF.centerX();
            pointF.y = rectF.bottom - height;
            a();
        } else {
            pointF2.x = rectF.left + width;
            pointF2.y = rectF.centerY();
            pointF.x = rectF.left + width2;
            pointF.y = rectF.centerY();
            a();
            pointF2.x = rectF.right - width2;
            pointF2.y = rectF.centerY();
            pointF.x = rectF.right - width;
            pointF.y = rectF.centerY();
            a();
        }
        c(canvas, this.c, this.e, this.d);
    }

    public final void e() {
        this.f14729a.rewind();
        this.b.rewind();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.cancel();
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.m;
        if (!rectF.isEmpty()) {
            canvas.translate(rectF.left, rectF.top);
            RectF rectF2 = this.l;
            rectF2.set(0.0f, 0.0f, rectF.width(), rectF.height());
            int saveLayer = canvas.saveLayer(new RectF(0.0f, 0.0f, rectF.width(), rectF.height()), null);
            int i = a.f14730a[this.p.ordinal()];
            PointF pointF = this.o;
            PointF pointF2 = this.n;
            Paint paint = this.d;
            Paint paint2 = this.e;
            Paint paint3 = this.c;
            switch (i) {
                case 1:
                    float[] fArr = {0.33333334f, 0.6666667f};
                    e();
                    for (int i2 = 0; i2 < 2; i2++) {
                        float f = fArr[i2];
                        float width = (rectF2.width() * f) + rectF2.left;
                        pointF2.x = width;
                        pointF2.y = rectF2.top;
                        pointF.x = width;
                        pointF.y = rectF2.bottom;
                        a();
                        float height = (rectF2.height() * f) + rectF2.top;
                        pointF2.x = rectF2.left;
                        pointF2.y = height;
                        pointF.x = rectF2.right;
                        pointF.y = height;
                        a();
                    }
                    c(canvas, paint3, paint2, paint);
                    break;
                case 2:
                    e();
                    float f2 = this.r;
                    float cos = f2 - ((f2 - this.s) * ((float) Math.cos(Math.toRadians(45.0d))));
                    pointF2.x = rectF2.right - cos;
                    pointF2.y = rectF2.top + cos;
                    pointF.x = rectF2.left + cos;
                    pointF.y = rectF2.bottom - cos;
                    a();
                    Pair<PointF, PointF> thirdPoints = getThirdPoints();
                    float f3 = (float) -1;
                    float f4 = f3 / ((rectF2.bottom - rectF2.top) / (rectF2.left - rectF2.right));
                    b(thirdPoints.component1(), f4, true);
                    b(thirdPoints.component2(), f4, false);
                    c(canvas, paint3, paint2, paint);
                    break;
                case 3:
                    e();
                    pointF2.x = rectF2.centerX();
                    pointF2.y = rectF2.top;
                    pointF.x = rectF2.centerX();
                    pointF.y = rectF2.bottom;
                    a();
                    pointF2.x = rectF2.left;
                    pointF2.y = rectF2.centerY();
                    pointF.x = rectF2.right;
                    pointF.y = rectF2.centerY();
                    a();
                    c(canvas, paint3, paint2, paint);
                    e();
                    float width2 = rectF2.width() * 0.048780486f * 0.5f;
                    pointF2.x = rectF2.centerX() - width2;
                    pointF2.y = rectF2.centerY();
                    pointF.x = rectF2.centerX() + width2;
                    pointF.y = rectF2.centerY();
                    a();
                    pointF2.x = rectF2.centerX();
                    pointF2.y = rectF2.centerY() - width2;
                    pointF.x = rectF2.centerX();
                    pointF.y = rectF2.centerY() + width2;
                    a();
                    c(canvas, this.f, this.h, this.g);
                    break;
                case 4:
                    float height2 = rectF2.height() * 0.15274824f;
                    float dimension = getResources().getDimension(R$dimen.photo_editor_ai_composition_symmetry_dashed_length);
                    float dimension2 = getResources().getDimension(R$dimen.photo_editor_ai_composition_symmetry_dashed_gap);
                    float f5 = this.q;
                    float f6 = ((float) 2) * f5;
                    e();
                    pointF2.x = rectF2.left;
                    pointF2.y = rectF2.centerY();
                    pointF.x = rectF2.right;
                    pointF.y = rectF2.centerY();
                    a();
                    c(canvas, paint3, paint2, paint);
                    e();
                    Path path = this.f14729a;
                    path.moveTo(rectF2.centerX(), rectF2.top + height2);
                    path.lineTo(rectF2.centerX(), rectF2.bottom - height2);
                    this.b.set(path);
                    DashPathEffect dashPathEffect = new DashPathEffect(new float[]{dimension, dimension2}, 0.0f);
                    DashPathEffect dashPathEffect2 = new DashPathEffect(new float[]{dimension - f6, f6 + dimension2}, -f5);
                    Paint paint4 = this.i;
                    paint4.setPathEffect(dashPathEffect);
                    Paint paint5 = this.j;
                    paint5.setPathEffect(dashPathEffect2);
                    Paint paint6 = this.k;
                    paint6.setPathEffect(dashPathEffect2);
                    c(canvas, paint4, paint5, paint6);
                    paint4.setPathEffect(null);
                    paint5.setPathEffect(null);
                    paint6.setPathEffect(null);
                    break;
                case 5:
                    d(canvas, false);
                    break;
                case 6:
                    d(canvas, true);
                    break;
            }
            canvas.restoreToCount(saveLayer);
        }
    }

    public final void setRuleType(AiCompositionRule aiCompositionRule) {
        Intrinsics.checkNotNullParameter(aiCompositionRule, "rule");
        this.p = aiCompositionRule;
        invalidate();
    }
}
