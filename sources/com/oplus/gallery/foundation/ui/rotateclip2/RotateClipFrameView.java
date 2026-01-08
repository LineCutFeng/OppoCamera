package com.oplus.gallery.foundation.ui.rotateclip2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.aiunit.vision.a38;
import com.oplus.aiunit.vision.iy0;
import com.oplus.aiunit.vision.k5j;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.q5j;
import com.oplus.aiunit.vision.r5j;
import com.oplus.aiunit.vision.s5j;
import com.oplus.aiunit.vision.t5j;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.u5j;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.z28;
import com.oplus.aiunit.vision.zw0;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: RotateClipFrameView.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001[J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002R\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R#\u0010\u0018\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010#R\"\u0010+\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010\r\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010\u0011R$\u00101\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00028\u0006@BX\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00106\u001a\u00020\b8\u0014X\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R*\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=RC\u0010I\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000407¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(B\u0012\u0004\u0012\u00020\u00040?8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HRT\u0010R\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(6\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u0004\u0018\u00010J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bS\u00109\u001a\u0004\bT\u0010;\"\u0004\bU\u0010=R\u0014\u0010Z\u001a\u00020W8BX\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Y¨\u0006\\"}, d2 = {"Lcom/oplus/gallery/foundation/ui/rotateclip2/RotateClipFrameView;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2;", "", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "", "setFrameRatio", "", "getClipHorizontalMargin", "Landroid/graphics/RectF;", "rect", "setStencilRect", "", "e", "Z", "isEnableTouch", "()Z", "setEnableTouch", "(Z)V", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "B", "Lkotlin/Lazy;", "getGrid3x3AlphaAnimator", "()Landroid/animation/ValueAnimator;", "grid3x3AlphaAnimator", "Lcom/oplus/gallery/foundation/ui/rotateclip2/RotateClipFrameView$a;", "G", "Lcom/oplus/gallery/foundation/ui/rotateclip2/RotateClipFrameView$a;", "getClipOperationListener", "()Lcom/oplus/gallery/foundation/ui/rotateclip2/RotateClipFrameView$a;", "setClipOperationListener", "(Lcom/oplus/gallery/foundation/ui/rotateclip2/RotateClipFrameView$a;)V", "clipOperationListener", "R", "getBackgroundMaskColor", "()I", "backgroundMaskColor", ExifInterface.LATITUDE_SOUTH, "getBackgroundColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, ExifInterface.GPS_DIRECTION_TRUE, "getEnableChangeMaskClip", "setEnableChangeMaskClip", "enableChangeMaskClip", "<set-?>", "U", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getClipRatio", "()F", "clipRatio", "V", "Landroid/graphics/RectF;", "getClipRect", "()Landroid/graphics/RectF;", "clipRect", "Lkotlin/Function0;", ExifInterface.LONGITUDE_WEST, "Lkotlin/jvm/functions/Function0;", "getOnZoomToCenter", "()Lkotlin/jvm/functions/Function0;", "setOnZoomToCenter", "(Lkotlin/jvm/functions/Function0;)V", "onZoomToCenter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "block", "a0", "Lkotlin/jvm/functions/Function1;", "getOnWaitNextGLFrame", "()Lkotlin/jvm/functions/Function1;", "setOnWaitNextGLFrame", "(Lkotlin/jvm/functions/Function1;)V", "onWaitNextGLFrame", "Lkotlin/Function2;", "withAnimation", "b0", "Lkotlin/jvm/functions/Function2;", "getOnClip", "()Lkotlin/jvm/functions/Function2;", "setOnClip", "(Lkotlin/jvm/functions/Function2;)V", "onClip", "c0", "getOnTouchDownDisplayArea", "setOnTouchDownDisplayArea", "onTouchDownDisplayArea", "Lcom/oplus/aiunit/vision/iy0;", "getAnimationState", "()Lcom/oplus/aiunit/vision/iy0;", "animationState", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RotateClipFrameView extends GestureRecognizerView2 {
    public static final /* synthetic */ int e0 = 0;
    public ValueAnimator A;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public a G;
    public final Lazy R;
    public final Lazy S;
    public boolean T;
    public float U;
    public Function0<Unit> W;
    public Function2<? super RectF, ? super Boolean, Unit> b0;
    public Function0<Unit> c0;
    public final k5j d;
    public ValueAnimator d0;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float q;
    public final float r;
    public final float x;
    public int z;
    public boolean e = true;
    public final RectF f = new RectF();
    public final Lazy B = LazyKt.lazy(new d(this));
    public final RectF H = new RectF();
    public final RectF O = new RectF();
    public final RectF P = new RectF();
    public final RectF Q = new RectF();
    public final RectF V = new RectF();
    public Function1<? super Function0<Unit>, Unit> a0 = f.INSTANCE;
    public final float w = getResources().getDimension(R$dimen.common_rotate_clip_center_line_stroke_width);
    public final float p = getResources().getDimension(R$dimen.common_rotate_clip_corner_line_width);
    public final float[] s = new float[16];
    public final float[] t = new float[16];
    public final float[] u = new float[64];
    public final float[] v = new float[4];
    public final float[] y = new float[48];

    /* compiled from: RotateClipFrameView.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a(RectF rectF);

        void b(RectF rectF);

        void c();
    }

    /* compiled from: RotateClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getColor(R$color.common_editor_background_editable));
        }
    }

    /* compiled from: RotateClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getColor(R$color.common_rotate_clip_background_color));
        }
    }

    /* compiled from: RotateClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<ValueAnimator> {
        final /* synthetic */ RotateClipFrameView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RotateClipFrameView rotateClipFrameView) {
            super(0);
            this.this$0 = rotateClipFrameView;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1$lambda$0(RotateClipFrameView rotateClipFrameView, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(rotateClipFrameView, "this$0");
            Intrinsics.checkNotNullParameter(valueAnimator, "animation");
            Paint paint = rotateClipFrameView.i;
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            paint.setAlpha(((Integer) animatedValue).intValue());
            rotateClipFrameView.postInvalidateOnAnimation();
        }

        @Override // kotlin.jvm.functions.Function0
        public final ValueAnimator invoke() {
            ValueAnimator ofInt = ValueAnimator.ofInt(178, 0);
            RotateClipFrameView rotateClipFrameView = this.this$0;
            ofInt.setStartDelay(1000);
            ofInt.addUpdateListener(new q5j(rotateClipFrameView, 0));
            return ofInt;
        }
    }

    /* compiled from: RotateClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $delayTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.$delayTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "hide3x3Grid delay time: " + this.$delayTime;
        }
    }

    /* compiled from: RotateClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(1);
        }

        public final void invoke(Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
            invoke((Function0<Unit>) function0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: RotateClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showGrid3x3Line";
        }
    }

    /* compiled from: RotateClipFrameView.kt */
    /* loaded from: classes9.dex */
    public static final class h extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RotateClipFrameView f14013a;
        public final /* synthetic */ boolean b;

        public h(RotateClipFrameView rotateClipFrameView, boolean z) {
            this.f14013a = rotateClipFrameView;
            this.b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f14013a.d0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i;
            Intrinsics.checkNotNullParameter(animator, "animation");
            if (this.b) {
                i = 255;
            } else {
                i = 0;
            }
            int i2 = RotateClipFrameView.e0;
            RotateClipFrameView rotateClipFrameView = this.f14013a;
            rotateClipFrameView.g.setAlpha((int) (((float) i) * 0.5f));
            rotateClipFrameView.h.setAlpha(i);
            rotateClipFrameView.d0 = null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RotateClipFrameView(Context context, k5j k5j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(k5j, "config");
        this.d = k5j;
        Paint paint = new Paint();
        this.g = paint;
        Paint paint2 = new Paint();
        this.h = paint2;
        Paint paint3 = new Paint();
        this.i = paint3;
        Paint paint4 = new Paint();
        this.j = paint4;
        Paint paint5 = new Paint();
        this.k = paint5;
        this.R = LazyKt.lazy(new c(context));
        this.S = LazyKt.lazy(new b(context));
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        int i = R$color.common_C12;
        paint3.setColor(context.getColor(i));
        float dimension = context.getResources().getDimension(R$dimen.common_rotate_clip_3x3_grid_line_stroke_width);
        this.m = dimension;
        paint3.setStrokeWidth(dimension);
        paint3.setAlpha(0);
        getAlpha();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(context.getColor(i));
        paint.setAlpha(127);
        float dimension2 = getResources().getDimension(R$dimen.common_rotate_clip_frame_line_stroke_width);
        this.l = dimension2;
        paint.setStrokeWidth(dimension2);
        float dimension3 = getResources().getDimension(R$dimen.common_rotate_clip_corner_line_shadow_radius);
        this.r = dimension3;
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        int i2 = R$color.common_white;
        paint2.setColor(context.getColor(i2));
        paint2.setShadowLayer(dimension3, 0.0f, 0.0f, this.F);
        float dimension4 = getResources().getDimension(R$dimen.common_rotate_clip_corner_line_stroke_width) + dimension2;
        this.x = dimension4;
        paint2.setStrokeWidth(dimension4);
        paint2.setStrokeCap(Paint.Cap.SQUARE);
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(context.getColor(i));
        paint4.setAlpha(255);
        float dimensionPixelSize = dimension2 + ((float) getResources().getDimensionPixelSize(R$dimen.common_rotate_clip_highlight_frame_line_stroke_width));
        this.o = dimensionPixelSize;
        paint4.setStrokeWidth(dimensionPixelSize);
        paint5.setAntiAlias(true);
        paint5.setStyle(Paint.Style.FILL);
        paint5.setColor(context.getColor(i2));
        float dimension5 = getResources().getDimension(R$dimen.common_rotate_clip_9x9_grid_line_stroke_width);
        this.n = dimension5;
        paint5.setStrokeWidth(dimension5);
        paint5.setAlpha(0);
        this.q = k5j.b;
    }

    private final iy0 getAnimationState() {
        return getAnimationProperties().f;
    }

    private final int getBackgroundColor() {
        return ((Number) this.S.getValue()).intValue();
    }

    private final int getBackgroundMaskColor() {
        return ((Number) this.R.getValue()).intValue();
    }

    private final int getClipHorizontalMargin() {
        return this.d.c;
    }

    private final ValueAnimator getGrid3x3AlphaAnimator() {
        return (ValueAnimator) this.B.getValue();
    }

    private final void setStencilRect(RectF rectF) {
        if (!Intrinsics.areEqual(this.H, rectF)) {
            this.P.set(rectF);
            invalidate();
        }
    }

    public static void u(RotateClipFrameView rotateClipFrameView, boolean z, r5j r5j, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        Function0 function0 = r5j;
        if ((i & 2) != 0) {
            function0 = s5j.INSTANCE;
        }
        Paint paint = rotateClipFrameView.k;
        if (z) {
            ValueAnimator valueAnimator = rotateClipFrameView.A;
            if (valueAnimator != null) {
                Intrinsics.checkNotNull(valueAnimator);
                valueAnimator.cancel();
            }
            if (paint.getAlpha() == 0) {
                function0.invoke();
                return;
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(89, 0);
            ofInt.setDuration(200L);
            ofInt.addListener(new t5j(rotateClipFrameView, function0));
            ofInt.addUpdateListener(new z28(rotateClipFrameView, 1));
            ofInt.start();
            rotateClipFrameView.A = ofInt;
            return;
        }
        ValueAnimator valueAnimator2 = rotateClipFrameView.A;
        if (valueAnimator2 != null) {
            Intrinsics.checkNotNull(valueAnimator2);
            valueAnimator2.cancel();
        }
        paint.setAlpha(0);
        rotateClipFrameView.postInvalidateOnAnimation();
    }

    public final void A(boolean z, boolean z2) {
        Paint paint = this.g;
        int i = 255;
        if (z && paint.getAlpha() == 255) {
            return;
        }
        if (z || paint.getAlpha() != 0) {
            ValueAnimator valueAnimator = this.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                int[] iArr = new int[2];
                iArr[0] = paint.getAlpha();
                if (!z) {
                    i = 0;
                }
                iArr[1] = i;
                ValueAnimator ofInt = ValueAnimator.ofInt(iArr);
                ofInt.setDuration(650L);
                ofInt.setInterpolator(new COUISpringInterpolator(0.6d, 0.0d));
                ofInt.addUpdateListener(new a38(this, 1));
                ofInt.addListener(new h(this, z));
                this.d0 = ofInt;
                ofInt.start();
                return;
            }
            if (!z) {
                i = 0;
            }
            paint.setAlpha((int) (((float) i) * 0.5f));
            this.h.setAlpha(i);
            postInvalidateOnAnimation();
        }
    }

    public final void B(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rect");
        if (!Intrinsics.areEqual(getClipRect(), rectF)) {
            getClipRect().set(rectF);
            this.H.set(getClipRect());
            if (!this.C) {
                this.O.set(getClipRect());
            }
            D(getClipRect());
            postInvalidateOnAnimation();
        }
    }

    public final void C(float f2, float f3, float f4, float f5, int i) {
        float[] fArr = this.y;
        fArr[i + 0] = f2;
        fArr[i + 1] = f3;
        fArr[i + 2] = f4;
        fArr[i + 3] = f5;
    }

    public final void D(RectF rectF) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float f2;
        float f3;
        float f4;
        float f5;
        if (!rectF.isEmpty()) {
            float f6 = this.l;
            float f7 = f6 / 2.0f;
            RectF rectF2 = new RectF(rectF.left + f7, rectF.top + f7, rectF.right - f7, rectF.bottom - f7);
            float f8 = f6 / 2.0f;
            int i = 0;
            while (true) {
                fArr = this.s;
                if (i >= 2) {
                    break;
                }
                float width = (rectF2.width() * ((float) i)) + rectF2.left;
                int i2 = i * 4;
                fArr[i2 + 0] = width;
                fArr[i2 + 1] = rectF2.top - f8;
                fArr[i2 + 2] = width;
                fArr[i2 + 3] = rectF2.bottom + f8;
                i++;
            }
            for (int i3 = 0; i3 < 2; i3++) {
                float height = (rectF2.height() * ((float) i3)) + rectF2.top;
                int i4 = (i3 * 4) + 8;
                fArr[i4 + 0] = rectF2.left - f8;
                fArr[i4 + 1] = height;
                fArr[i4 + 2] = rectF2.right + f8;
                fArr[i4 + 3] = height;
            }
            float f9 = (float) 3;
            float width2 = rectF2.width() / f9;
            float f10 = this.m / 2.0f;
            int i5 = 1;
            while (true) {
                fArr2 = this.t;
                if (i5 >= 3) {
                    break;
                }
                float f11 = (((float) i5) * width2) + rectF2.left;
                int i6 = (i5 - 1) * 4;
                fArr2[i6 + 0] = f11;
                fArr2[i6 + 1] = rectF2.top + f10;
                fArr2[i6 + 2] = f11;
                fArr2[i6 + 3] = rectF2.bottom - f10;
                i5++;
            }
            float height2 = rectF2.height() / f9;
            for (int i7 = 1; i7 < 3; i7++) {
                float f12 = (((float) i7) * height2) + rectF2.top;
                int i8 = ((i7 - 1) * 4) + 8;
                fArr2[i8 + 0] = rectF2.left + f10;
                fArr2[i8 + 1] = f12;
                fArr2[i8 + 2] = rectF2.right - f10;
                fArr2[i8 + 3] = f12;
            }
            float f13 = (float) 9;
            float width3 = rectF2.width() / f13;
            float f14 = this.n / 2.0f;
            int i9 = 1;
            while (true) {
                fArr3 = this.u;
                if (i9 >= 9) {
                    break;
                }
                float f15 = (((float) i9) * width3) + rectF2.left;
                int i10 = (i9 - 1) * 4;
                fArr3[i10 + 0] = f15;
                fArr3[i10 + 1] = rectF2.top + f14;
                fArr3[i10 + 2] = f15;
                fArr3[i10 + 3] = rectF2.bottom - f14;
                i9++;
            }
            float height3 = rectF2.height() / f13;
            for (int i11 = 1; i11 < 9; i11++) {
                float f16 = (((float) i11) * height3) + rectF2.top;
                int i12 = ((i11 - 1) * 4) + 32;
                fArr3[i12 + 0] = rectF2.left + f14;
                fArr3[i12 + 1] = f16;
                fArr3[i12 + 2] = rectF2.right - f14;
                fArr3[i12 + 3] = f16;
            }
            float f17 = this.x / 2.0f;
            float f18 = (rectF2.left - f17) + f6;
            float f19 = (rectF2.top - f17) + f6;
            float f20 = (rectF2.right + f17) - f6;
            float f21 = (rectF2.bottom + f17) - f6;
            int i13 = 0;
            while (true) {
                f2 = this.p;
                if (i13 >= 2) {
                    break;
                }
                float f22 = ((f20 - f18) * ((float) i13)) + f18;
                C(f22, f19, f22, f19 + f2, i13 * 4);
                i13++;
            }
            for (int i14 = 0; i14 < 2; i14++) {
                float f23 = ((f20 - f18) * ((float) i14)) + f18;
                C(f23, f21 - f2, f23, f21, (i14 * 4) + 8);
            }
            for (int i15 = 0; i15 < 2; i15++) {
                float f24 = ((f21 - f19) * ((float) i15)) + f19;
                C(f18, f24, f18 + f2, f24, (i15 * 4) + 16);
            }
            for (int i16 = 0; i16 < 2; i16++) {
                float f25 = ((f21 - f19) * ((float) i16)) + f19;
                C(f20 - f2, f25, f20, f25, (i16 * 4) + 24);
            }
            int i17 = 0;
            while (true) {
                f3 = this.w;
                if (i17 >= 2) {
                    break;
                }
                float f26 = (float) 2;
                float f27 = (f21 + f19) / f26;
                if (i17 == 0) {
                    f5 = f18;
                } else {
                    f5 = f20;
                }
                float f28 = f3 / f26;
                C(f5, f27 - f28, f5, f28 + f27, (i17 * 4) + 32);
                i17++;
            }
            for (int i18 = 0; i18 < 2; i18++) {
                if (i18 == 0) {
                    f4 = f19;
                } else {
                    f4 = f21;
                }
                float f29 = (float) 2;
                float f30 = (f18 + f20) / f29;
                float f31 = f3 / f29;
                C(f30 - f31, f4, f31 + f30, f4, (i18 * 4) + 40);
            }
        }
    }

    public final void E(int i, RectF rectF) {
        if (!rectF.isEmpty()) {
            float f2 = this.o / 2.0f;
            float f3 = this.l;
            float f4 = (rectF.left - f2) + f3;
            float f5 = (rectF.top - f2) + f3;
            float f6 = (rectF.right + f2) - f3;
            float f7 = (rectF.bottom + f2) - f3;
            float[] fArr = this.v;
            if (i == 1) {
                fArr[0] = f4;
                fArr[1] = f5;
                fArr[2] = f4;
                fArr[3] = f7;
            } else if (i == 2) {
                fArr[0] = f4;
                fArr[1] = f5;
                fArr[2] = f6;
                fArr[3] = f5;
            } else if (i == 4) {
                fArr[0] = f6;
                fArr[1] = f5;
                fArr[2] = f6;
                fArr[3] = f7;
            } else if (i != 8) {
                fArr[0] = -1.0f;
                fArr[1] = -1.0f;
                fArr[2] = -1.0f;
                fArr[3] = -1.0f;
            } else {
                fArr[0] = f4;
                fArr[1] = f7;
                fArr[2] = f6;
                fArr[3] = f7;
            }
        }
    }

    public final a getClipOperationListener() {
        return this.G;
    }

    public final float getClipRatio() {
        return this.U;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2
    public RectF getClipRect() {
        return this.V;
    }

    public final boolean getEnableChangeMaskClip() {
        return this.T;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super android.graphics.RectF, ? super java.lang.Boolean, kotlin.Unit>, kotlin.jvm.functions.Function2<android.graphics.RectF, java.lang.Boolean, kotlin.Unit> */
    public final Function2<RectF, Boolean, Unit> getOnClip() {
        return this.b0;
    }

    public final Function0<Unit> getOnTouchDownDisplayArea() {
        return this.c0;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit>, kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> */
    public final Function1<Function0<Unit>, Unit> getOnWaitNextGLFrame() {
        return this.a0;
    }

    public final Function0<Unit> getOnZoomToCenter() {
        return this.W;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.kdj.b
    public final boolean i(float f2, float f3, float f4, float f5, float f6, float f7, kdj kdj) {
        Intrinsics.checkNotNullParameter(kdj, "detector");
        this.D = true;
        super.i(f2, f3, f4, f5, f6, f7, kdj);
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, com.oplus.aiunit.vision.t5n.a
    public final boolean n(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        a aVar;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if ((this.z & 15) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (function0 = this.W) != null) {
            function0.invoke();
        }
        if ((this.z & 15) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (aVar = this.G) != null) {
            aVar.a(getClipRect());
        }
        if ((this.z & 16) == 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            u(this, true, null, 2);
        }
        t(200);
        float[] fArr = this.v;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        fArr[2] = -1.0f;
        fArr[3] = -1.0f;
        this.D = false;
        this.C = false;
        this.z = 0;
        invalidate();
        return true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ogj.r(this);
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        boolean z2 = false;
        this.D = false;
        RectF rectF = this.Q;
        if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        Function0<Unit> function0 = this.c0;
        if (function0 != null) {
            function0.invoke();
        }
        this.T = false;
        if (motionEvent.getY() > rectF.bottom) {
            return false;
        }
        this.C = true;
        s(motionEvent.getX(), motionEvent.getY());
        int i = this.z;
        if ((i & 15) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if ((i & 16) == 16) {
            z2 = true;
        }
        if (z2) {
            z();
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = this.g;
        int alpha = Color.alpha(getBackgroundColor());
        int alpha2 = (int) ((((float) (255 - alpha)) * (((float) (255 - paint.getAlpha())) / 255.0f)) + ((float) alpha));
        int red = Color.red(getBackgroundColor());
        int green = Color.green(getBackgroundColor());
        int blue = Color.blue(getBackgroundColor());
        canvas.save();
        canvas.clipRect(this.P);
        canvas.drawARGB(alpha2, red, green, blue);
        canvas.restore();
        boolean z = this.T;
        RectF rectF = this.H;
        RectF rectF2 = this.O;
        if (z) {
            rectF2.set(rectF);
        }
        canvas.save();
        canvas.clipRect(rectF2);
        canvas.drawColor(getBackgroundMaskColor(), PorterDuff.Mode.DST_OUT);
        canvas.restore();
        canvas.save();
        canvas.clipRect(rectF);
        canvas.drawColor(getBackgroundMaskColor(), PorterDuff.Mode.CLEAR);
        canvas.restore();
        canvas.drawLines(this.s, paint);
        canvas.drawLines(this.u, this.k);
        canvas.drawLines(this.t, this.i);
        canvas.drawLines(this.v, this.j);
        int argb = Color.argb(0.0f, 0.0f, 0.0f, 0.0f);
        this.F = argb;
        Paint paint2 = this.h;
        paint2.setShadowLayer(this.r, 0.0f, 0.0f, argb);
        canvas.drawLines(this.y, paint2);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            ogj.s(this, i, i2, i3, i4);
            setStencilRect(new RectF((float) i, (float) i2, (float) i3, (float) i4));
            x(getAnimationProperties().i);
        }
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        boolean z;
        boolean z2;
        Function2<? super RectF, ? super Boolean, Unit> function2;
        Intrinsics.checkNotNullParameter(motionEvent2, "e2");
        if (!this.D) {
            if ((this.z & 15) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                RectF finalDrawingBound = getFinalDrawingBound();
                RectF rectF = this.f;
                if (!rectF.setIntersect(finalDrawingBound, getAnimationProperties().i)) {
                    rectF.set(finalDrawingBound);
                }
                float f4 = this.U;
                if (f4 == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                float f5 = this.q;
                k5j k5j = this.d;
                if (z2) {
                    float f6 = k5j.f6160a;
                    if ((this.z & 1) == 1) {
                        getClipRect().left -= f2;
                        getClipRect().left = ((Number) tgc.f(Float.valueOf(getClipRect().left), Float.valueOf(rectF.left), Float.valueOf(getClipRect().right - f5))).floatValue();
                    }
                    if ((this.z & 4) == 4) {
                        getClipRect().right -= f2;
                        getClipRect().right = ((Number) tgc.f(Float.valueOf(getClipRect().right), Float.valueOf(getClipRect().left + f5), Float.valueOf(rectF.right))).floatValue();
                    }
                    if ((this.z & 2) == 2) {
                        getClipRect().top -= f3;
                        getClipRect().top = ((Number) tgc.f(Float.valueOf(getClipRect().top), Float.valueOf(rectF.top), Float.valueOf(getClipRect().bottom - f6))).floatValue();
                    }
                    if ((this.z & 8) == 8) {
                        getClipRect().bottom -= f3;
                        getClipRect().bottom = ((Number) tgc.f(Float.valueOf(getClipRect().bottom), Float.valueOf(getClipRect().top + f6), Float.valueOf(rectF.bottom))).floatValue();
                    }
                } else {
                    int i = this.z;
                    if ((i & 3) == 3) {
                        float f7 = k5j.f6160a;
                        float[] j = w90.j(getClipRect().right, getClipRect().bottom, getClipRect().left, getClipRect().top, getClipRect().left - f2, getClipRect().top - f3);
                        if (j != null) {
                            getClipRect().left = j[0];
                            getClipRect().top = j[1];
                            float f8 = getClipRect().left;
                            float f9 = rectF.left;
                            if (f8 >= f9) {
                                f9 = getClipRect().left;
                            }
                            float f10 = getClipRect().right;
                            float f11 = rectF.right;
                            if (f10 <= f11) {
                                f11 = getClipRect().right;
                            }
                            float f12 = getClipRect().top;
                            float f13 = rectF.top;
                            if (f12 >= f13) {
                                f13 = getClipRect().top;
                            }
                            float f14 = getClipRect().bottom;
                            float f15 = rectF.bottom;
                            if (f14 <= f15) {
                                f15 = getClipRect().bottom;
                            }
                            float j2 = oya.j(f4, 1.0f, f11 - f9, f15 - f13, 2);
                            float f16 = f7 * f4;
                            float f17 = f4 * j2;
                            float f18 = j2 * 1.0f;
                            float width = getClipRect().width();
                            float height = getClipRect().height();
                            if (width > f17 || height > f18) {
                                getClipRect().left = getClipRect().right - f17;
                                getClipRect().top = getClipRect().bottom - f18;
                            }
                            if (width < f16 || height < f7) {
                                getClipRect().left = getClipRect().right - f16;
                                getClipRect().top = getClipRect().bottom - f7;
                            }
                        }
                    } else if ((i & 9) == 9) {
                        float f19 = k5j.f6160a;
                        float[] j3 = w90.j(getClipRect().right, getClipRect().top, getClipRect().left, getClipRect().bottom, getClipRect().left - f2, getClipRect().bottom - f3);
                        if (j3 != null) {
                            getClipRect().left = j3[0];
                            getClipRect().bottom = j3[1];
                            float f20 = getClipRect().left;
                            float f21 = rectF.left;
                            if (f20 >= f21) {
                                f21 = getClipRect().left;
                            }
                            float f22 = getClipRect().right;
                            float f23 = rectF.right;
                            if (f22 <= f23) {
                                f23 = getClipRect().right;
                            }
                            float f24 = getClipRect().top;
                            float f25 = rectF.top;
                            if (f24 >= f25) {
                                f25 = getClipRect().top;
                            }
                            float f26 = getClipRect().bottom;
                            float f27 = rectF.bottom;
                            if (f26 <= f27) {
                                f27 = getClipRect().bottom;
                            }
                            float j4 = oya.j(f4, 1.0f, f23 - f21, f27 - f25, 2);
                            float f28 = f19 * f4;
                            float f29 = f4 * j4;
                            float f30 = j4 * 1.0f;
                            float width2 = getClipRect().width();
                            float height2 = getClipRect().height();
                            if (width2 > f29 || height2 > f30) {
                                getClipRect().left = getClipRect().right - f29;
                                getClipRect().bottom = getClipRect().top + f30;
                            }
                            if (width2 < f28 || height2 < f19) {
                                getClipRect().left = getClipRect().right - f28;
                                getClipRect().bottom = getClipRect().top + f19;
                            }
                        }
                    } else if ((i & 12) == 12) {
                        float f31 = k5j.f6160a;
                        float[] j5 = w90.j(getClipRect().left, getClipRect().top, getClipRect().right, getClipRect().bottom, getClipRect().right - f2, getClipRect().bottom - f3);
                        if (j5 != null) {
                            getClipRect().right = j5[0];
                            getClipRect().bottom = j5[1];
                            float f32 = getClipRect().left;
                            float f33 = rectF.left;
                            if (f32 >= f33) {
                                f33 = getClipRect().left;
                            }
                            float f34 = getClipRect().right;
                            float f35 = rectF.right;
                            if (f34 <= f35) {
                                f35 = getClipRect().right;
                            }
                            float f36 = getClipRect().top;
                            float f37 = rectF.top;
                            if (f36 >= f37) {
                                f37 = getClipRect().top;
                            }
                            float f38 = getClipRect().bottom;
                            float f39 = rectF.bottom;
                            if (f38 <= f39) {
                                f39 = getClipRect().bottom;
                            }
                            float j6 = oya.j(f4, 1.0f, f35 - f33, f39 - f37, 2);
                            float f40 = f31 * f4;
                            float f41 = f4 * j6;
                            float f42 = j6 * 1.0f;
                            float width3 = getClipRect().width();
                            float height3 = getClipRect().height();
                            if (width3 > f41 || height3 > f42) {
                                getClipRect().right = getClipRect().left + f41;
                                getClipRect().bottom = getClipRect().top + f42;
                            }
                            if (width3 < f40 || height3 < f31) {
                                getClipRect().right = getClipRect().left + f40;
                                getClipRect().bottom = getClipRect().top + f31;
                            }
                        }
                    } else if ((i & 6) == 6) {
                        float f43 = k5j.f6160a;
                        float[] j7 = w90.j(getClipRect().left, getClipRect().bottom, getClipRect().right, getClipRect().top, getClipRect().right - f2, getClipRect().top - f3);
                        if (j7 != null) {
                            getClipRect().right = j7[0];
                            getClipRect().top = j7[1];
                            float f44 = getClipRect().left;
                            float f45 = rectF.left;
                            if (f44 >= f45) {
                                f45 = getClipRect().left;
                            }
                            float f46 = getClipRect().right;
                            float f47 = rectF.right;
                            if (f46 <= f47) {
                                f47 = getClipRect().right;
                            }
                            float f48 = getClipRect().top;
                            float f49 = rectF.top;
                            if (f48 >= f49) {
                                f49 = getClipRect().top;
                            }
                            float f50 = getClipRect().bottom;
                            float f51 = rectF.bottom;
                            if (f50 <= f51) {
                                f51 = getClipRect().bottom;
                            }
                            float j8 = oya.j(f4, 1.0f, f47 - f45, f51 - f49, 2);
                            float f52 = f43 * f4;
                            float f53 = f4 * j8;
                            float f54 = j8 * 1.0f;
                            float width4 = getClipRect().width();
                            float height4 = getClipRect().height();
                            if (width4 > f53 || height4 > f54) {
                                getClipRect().right = getClipRect().left + f53;
                                getClipRect().top = getClipRect().bottom - f54;
                            }
                            if (width4 < f52 || height4 < f43) {
                                getClipRect().right = getClipRect().left + f52;
                                getClipRect().top = getClipRect().bottom - f43;
                            }
                        }
                    } else if ((i & 1) == 1) {
                        float f55 = k5j.f6160a;
                        getClipRect().left -= f2;
                        getClipRect().left = ((Number) tgc.f(Float.valueOf(getClipRect().left), Float.valueOf(rectF.left), Float.valueOf(getClipRect().right - f5))).floatValue();
                        float width5 = getClipRect().width() / f4;
                        float height5 = width5 - getClipRect().height();
                        if (width5 > rectF.height()) {
                            getClipRect().right -= f2;
                        } else if (width5 < f55) {
                            getClipRect().left += f2;
                        } else {
                            float f56 = height5 / 2.0f;
                            getClipRect().top -= f56;
                            getClipRect().bottom += f56;
                        }
                    } else if ((i & 4) == 4) {
                        float f57 = k5j.f6160a;
                        getClipRect().right -= f2;
                        getClipRect().right = ((Number) tgc.f(Float.valueOf(getClipRect().right), Float.valueOf(getClipRect().left + f5), Float.valueOf(rectF.right))).floatValue();
                        float width6 = getClipRect().width() / f4;
                        float height6 = width6 - getClipRect().height();
                        if (width6 > rectF.height()) {
                            getClipRect().left -= f2;
                        } else if (width6 < f57) {
                            getClipRect().right += f2;
                        } else {
                            float f58 = height6 / 2.0f;
                            getClipRect().top -= f58;
                            getClipRect().bottom += f58;
                        }
                    } else if ((i & 2) == 2) {
                        float f59 = k5j.f6160a;
                        getClipRect().top -= f3;
                        getClipRect().top = ((Number) tgc.f(Float.valueOf(getClipRect().top), Float.valueOf(rectF.top), Float.valueOf(getClipRect().bottom - f59))).floatValue();
                        float height7 = getClipRect().height() * f4;
                        float width7 = height7 - getClipRect().width();
                        if (height7 > rectF.width()) {
                            getClipRect().bottom -= f3;
                        } else if (height7 < f5) {
                            getClipRect().top += f3;
                        } else {
                            float f60 = width7 / 2.0f;
                            getClipRect().left -= f60;
                            getClipRect().right += f60;
                        }
                    } else if ((i & 8) == 8) {
                        float f61 = k5j.f6160a;
                        getClipRect().bottom -= f3;
                        getClipRect().bottom = ((Number) tgc.f(Float.valueOf(getClipRect().bottom), Float.valueOf(getClipRect().top + f61), Float.valueOf(rectF.bottom))).floatValue();
                        float height8 = getClipRect().height() * f4;
                        float width8 = height8 - getClipRect().width();
                        if (height8 > rectF.width()) {
                            getClipRect().top -= f3;
                        } else if (height8 < f5) {
                            getClipRect().bottom += f3;
                        } else {
                            float f62 = width8 / 2.0f;
                            getClipRect().left -= f62;
                            getClipRect().right += f62;
                        }
                    }
                }
                getClipRect().intersect(getAnimationProperties().i);
                this.H.set(getClipRect());
                E(this.z, getClipRect());
                D(getClipRect());
                a aVar = this.G;
                if (aVar != null) {
                    aVar.b(getClipRect());
                }
                if (!Intrinsics.areEqual(getAnimationProperties().g.b(), getClipRect()) && (function2 = this.b0) != null) {
                    function2.invoke(getClipRect(), Boolean.FALSE);
                }
                invalidate();
                y();
            }
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (!this.e) {
            kg8.H("RotateClipFrameView", 3, u5j.INSTANCE);
            this.E = true;
            z = true;
        } else {
            if (motionEvent.getAction() == 0 && !this.Q.contains(motionEvent.getX(), motionEvent.getY()) && !s(motionEvent.getX(), motionEvent.getY())) {
                this.E = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.E = false;
            }
            z = this.E;
        }
        if (z || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00a2, code lost:
        if (java.lang.Math.abs(r11 - getClipRect().left) <= java.lang.Math.abs(r11 - getClipRect().right)) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00cd, code lost:
        if (java.lang.Math.abs(r12 - getClipRect().top) <= java.lang.Math.abs(r12 - getClipRect().bottom)) goto L_0x00d2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean s(float r11, float r12) {
        /*
        // Method dump skipped, instructions count: 242
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView.s(float, float):boolean");
    }

    public final void setClipOperationListener(a aVar) {
        this.G = aVar;
    }

    public final void setEnableChangeMaskClip(boolean z) {
        this.T = z;
    }

    public final void setEnableTouch(boolean z) {
        this.e = z;
    }

    public final void setFrameRatio(float f2) {
        boolean z;
        float f3;
        float f4;
        kg8.e("RotateClipFrameView", "[setFrameRatio] ratio is " + f2, null);
        this.U = f2;
        if (f2 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF = new RectF(getAnimationProperties().g.a());
            RectF finalDrawingBound = getFinalDrawingBound();
            float coerceAtMost = RangesKt.coerceAtMost(finalDrawingBound.width(), getDisplayRect().width());
            float coerceAtMost2 = RangesKt.coerceAtMost(finalDrawingBound.height(), getDisplayRect().height());
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            if (f2 < rectF.width() / rectF.height()) {
                f4 = rectF.width();
                f3 = f4 / f2;
            } else {
                float height = rectF.height();
                f4 = f2 * height;
                f3 = height;
            }
            float j = oya.j(f4, f3, coerceAtMost, coerceAtMost2, 2);
            if (j > 1.0f) {
                j = 1.0f;
            }
            float f5 = f4 * j;
            float f6 = f3 * j;
            float f7 = this.U;
            float f8 = this.d.f6160a;
            float f9 = f7 * f8;
            if (f5 < f9 || f6 < f8) {
                f5 = f9;
                f6 = f8;
            }
            float f10 = f5 / 2.0f;
            float f11 = f6 / 2.0f;
            RectF rectF2 = new RectF(centerX - f10, centerY - f11, centerX + f10, centerY + f11);
            iy0 animationState = getAnimationState();
            animationState.getClass();
            if (!animationState.f5674a.b(zw0.a.h)) {
                Function2<? super RectF, ? super Boolean, Unit> function2 = this.b0;
                if (function2 != null) {
                    function2.invoke(rectF2, Boolean.TRUE);
                }
                Function0<Unit> function0 = this.W;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.T = true;
        }
    }

    public final void setOnClip(Function2<? super RectF, ? super Boolean, Unit> function2) {
        this.b0 = function2;
    }

    public final void setOnTouchDownDisplayArea(Function0<Unit> function0) {
        this.c0 = function0;
    }

    public final void setOnWaitNextGLFrame(Function1<? super Function0<Unit>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.a0 = function1;
    }

    public final void setOnZoomToCenter(Function0<Unit> function0) {
        this.W = function0;
    }

    public final void t(long j) {
        kg8.c("RotateClipFrameView", 3, new e(j));
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        Paint paint = this.i;
        if (i > 0) {
            getGrid3x3AlphaAnimator().cancel();
            if (paint.getAlpha() != 0) {
                getGrid3x3AlphaAnimator().setDuration(j);
                getGrid3x3AlphaAnimator().start();
                return;
            }
            return;
        }
        getGrid3x3AlphaAnimator().cancel();
        paint.setAlpha(0);
        postInvalidateOnAnimation();
    }

    public final boolean v() {
        iy0 animationState = getAnimationState();
        animationState.getClass();
        if (!animationState.f5674a.b(zw0.e.h)) {
            iy0 animationState2 = getAnimationState();
            animationState2.getClass();
            if (!animationState2.f5674a.b(zw0.a.h)) {
                return false;
            }
        }
        return true;
    }

    public final void w(boolean z) {
        onAnimationEnd();
        if (!isInTouchMode()) {
            this.T = false;
        }
        if (v()) {
            A(true, z);
        }
        invalidate();
    }

    public final void x(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "previewArea");
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.common_touchable_offset);
        boolean booleanValue = this.d.d.invoke().booleanValue();
        RectF rectF2 = this.Q;
        if (booleanValue) {
            rectF2.set((float) getLeft(), (float) getTop(), rectF.right + ((float) dimensionPixelOffset), (float) getBottom());
        } else {
            rectF2.set((float) getLeft(), (float) getTop(), (float) getMeasuredWidth(), rectF.bottom + ((float) dimensionPixelOffset));
        }
        setFrameRatio(this.U);
        this.T = true;
    }

    public final void y() {
        kg8.c("RotateClipFrameView", 3, g.INSTANCE);
        getGrid3x3AlphaAnimator().cancel();
        Paint paint = this.i;
        if (paint.getAlpha() != 178) {
            paint.setAlpha(178);
            postInvalidateOnAnimation();
        }
    }

    public final void z() {
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Paint paint = this.k;
        if (paint.getAlpha() != 89) {
            paint.setAlpha(89);
            postInvalidateOnAnimation();
        }
    }
}
