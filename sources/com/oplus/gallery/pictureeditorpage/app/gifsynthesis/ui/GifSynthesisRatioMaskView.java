package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifSynthesisRatioMaskView.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001b\u0010\r\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001b\u0010\u0010\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001b\u0010\u0015\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ui/GifSynthesisRatioMaskView;", "Landroid/view/View;", "", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getInvisibleAreaColor", "()I", "invisibleAreaColor", "b", "getGridFrameColor", "gridFrameColor", "d", "getGridLineColor", "gridLineColor", "e", "getTimelyGridLineAlpha", "timelyGridLineAlpha", "", "f", "getGridStrokeWidth", "()F", "gridStrokeWidth", "Landroid/graphics/Paint;", "g", "getGridLinePaint", "()Landroid/graphics/Paint;", "gridLinePaint", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGifSynthesisRatioMaskView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisRatioMaskView.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ui/GifSynthesisRatioMaskView\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,203:1\n344#2,3:204\n*S KotlinDebug\n*F\n+ 1 GifSynthesisRatioMaskView.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ui/GifSynthesisRatioMaskView\n*L\n144#1:204,3\n*E\n"})
/* loaded from: classes10.dex */
public final class GifSynthesisRatioMaskView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15278a = LazyKt.lazy(new e(this));
    public final Lazy b = LazyKt.lazy(new a(this));
    public float c = 1.0f;
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(new f(this));
    public final Lazy f = LazyKt.lazy(new d(this));
    public final Lazy g = LazyKt.lazy(new c(this));
    public final RectF h = new RectF();
    public final RectF i = new RectF();

    /* compiled from: GifSynthesisRatioMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ GifSynthesisRatioMaskView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GifSynthesisRatioMaskView gifSynthesisRatioMaskView) {
            super(0);
            this.this$0 = gifSynthesisRatioMaskView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getColor(R$color.picture3d_white, null));
        }
    }

    /* compiled from: GifSynthesisRatioMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ GifSynthesisRatioMaskView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GifSynthesisRatioMaskView gifSynthesisRatioMaskView) {
            super(0);
            this.this$0 = gifSynthesisRatioMaskView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getColor(R$color.picture3d_translucent_white, null));
        }
    }

    /* compiled from: GifSynthesisRatioMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Paint> {
        final /* synthetic */ GifSynthesisRatioMaskView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(GifSynthesisRatioMaskView gifSynthesisRatioMaskView) {
            super(0);
            this.this$0 = gifSynthesisRatioMaskView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint();
            GifSynthesisRatioMaskView gifSynthesisRatioMaskView = this.this$0;
            paint.setAntiAlias(true);
            paint.setColor(gifSynthesisRatioMaskView.getGridLineColor());
            paint.setStrokeWidth(gifSynthesisRatioMaskView.getGridStrokeWidth());
            return paint;
        }
    }

    /* compiled from: GifSynthesisRatioMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Float> {
        final /* synthetic */ GifSynthesisRatioMaskView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(GifSynthesisRatioMaskView gifSynthesisRatioMaskView) {
            super(0);
            this.this$0 = gifSynthesisRatioMaskView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.getResources().getDimension(R$dimen.picture3d_gif_synthesis_clip_ratio_grid_line_wh));
        }
    }

    /* compiled from: GifSynthesisRatioMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ GifSynthesisRatioMaskView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(GifSynthesisRatioMaskView gifSynthesisRatioMaskView) {
            super(0);
            this.this$0 = gifSynthesisRatioMaskView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getColor(R$color.picture3d_editor_background_editable, null));
        }
    }

    /* compiled from: GifSynthesisRatioMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ GifSynthesisRatioMaskView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(GifSynthesisRatioMaskView gifSynthesisRatioMaskView) {
            super(0);
            this.this$0 = gifSynthesisRatioMaskView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(Color.alpha(this.this$0.getGridLineColor()));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GifSynthesisRatioMaskView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setForceDarkAllowed(false);
    }

    private final int getGridFrameColor() {
        return ((Number) this.b.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public final int getGridLineColor() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final Paint getGridLinePaint() {
        return (Paint) this.g.getValue();
    }

    /* access modifiers changed from: private */
    public final float getGridStrokeWidth() {
        return ((Number) this.f.getValue()).floatValue();
    }

    private final int getInvisibleAreaColor() {
        return ((Number) this.f15278a.getValue()).intValue();
    }

    private final int getTimelyGridLineAlpha() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final void c(float f2, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "visibleRect");
        this.h.set(rectF);
        this.c = f2;
        getGridLinePaint().setAlpha((int) (((float) getTimelyGridLineAlpha()) * f2));
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.h;
        if (!rectF.isEmpty()) {
            canvas.save();
            canvas.clipOutRect(rectF);
            canvas.drawColor(getInvisibleAreaColor());
            canvas.restore();
            canvas.save();
            RectF rectF2 = this.i;
            rectF2.set(rectF);
            canvas.clipRect(rectF2);
            rectF2.inset(getGridStrokeWidth(), getGridStrokeWidth());
            Rect rect = new Rect();
            rectF2.roundOut(rect);
            canvas.clipOutRect(rect);
            canvas.drawARGB((int) (((float) Color.alpha(getGridFrameColor())) * this.c), Color.red(getGridFrameColor()), Color.green(getGridFrameColor()), Color.blue(getGridFrameColor()));
            canvas.restore();
            float width = rectF.width();
            float height = rectF.height();
            float f2 = rectF.top;
            float f3 = (float) 3;
            float f4 = (height / f3) + f2;
            float f5 = (float) 2;
            float f6 = ((height * f5) / f3) + f2;
            float f7 = rectF.left;
            float f8 = f7 + 0.0f;
            float f9 = f7 + width;
            float f10 = (width / f3) + f7;
            float f11 = ((width * f5) / f3) + f7;
            float f12 = 0.0f + f2;
            float f13 = f2 + height;
            canvas.drawLines(new float[]{f8, f4, f9, f4, f8, f6, f9, f6, f10, f12, f10, f13, f11, f12, f11, f13}, getGridLinePaint());
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
