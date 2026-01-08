package com.oplus.gallery.cobox.preview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.animation.PathInterpolator;
import androidx.annotation.ColorInt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.ex3;
import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.sed;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vw0;
import com.oplus.aiunit.vision.yfb;
import com.oplus.aiunit.vision.zfb;
import com.oplus.aiunit.vision.zii;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* compiled from: CoBoxView.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0007\u0005\r\u0015\u001dMNOB\u001d\b\u0007\u0012\u0006\u0010H\u001a\u00020G\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I¢\u0006\u0004\bK\u0010LR+\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038V@VX\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f8V@VX\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"RN\u0010.\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$2\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$8\u0016@VX\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R0\u00106\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020&\u0018\u00010/8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078VX\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010>\u001a\u00020;8F¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0011\u0010B\u001a\u00020?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0011\u0010F\u001a\u00020C8F¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006P"}, d2 = {"Lcom/oplus/gallery/cobox/preview/CoBoxView;", "Landroid/view/SurfaceView;", "", "Lcom/oplus/gallery/cobox/preview/ColorSpec;", "<set-?>", com.baidu.mapauto.auth.net.a.b, "Lkotlin/properties/ObservableProperty;", "getColorSpec", "()Lcom/oplus/gallery/cobox/preview/ColorSpec;", "setColorSpec", "(Lcom/oplus/gallery/cobox/preview/ColorSpec;)V", "colorSpec", "Lcom/oplus/aiunit/vision/tii;", "b", "Lcom/oplus/aiunit/vision/sv0;", "getPreviewArea", "()Lcom/oplus/aiunit/vision/tii;", "setPreviewArea", "(Lcom/oplus/aiunit/vision/tii;)V", "previewArea", "", "c", "Z", "getNeedPreviewAreaChangeAnimation", "()Z", "setNeedPreviewAreaChangeAnimation", "(Z)V", "needPreviewAreaChangeAnimation", "Lcom/oplus/gallery/cobox/preview/CoBoxView$e;", "d", "Lcom/oplus/gallery/cobox/preview/CoBoxView$e;", "getGxRunner$libcobox_release", "()Lcom/oplus/gallery/cobox/preview/CoBoxView$e;", "setGxRunner$libcobox_release", "(Lcom/oplus/gallery/cobox/preview/CoBoxView$e;)V", "gxRunner", "Lkotlin/Function2;", "", "", "value", "i", "Lkotlin/jvm/functions/Function2;", "getOnPreviewSizeChanged", "()Lkotlin/jvm/functions/Function2;", "setOnPreviewSizeChanged", "(Lkotlin/jvm/functions/Function2;)V", "onPreviewSizeChanged", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "getOnPreviewAreaChanged", "()Lkotlin/jvm/functions/Function1;", "setOnPreviewAreaChanged", "(Lkotlin/jvm/functions/Function1;)V", "onPreviewAreaChanged", "Lcom/oplus/aiunit/vision/h3b;", "getPreviewSize", "()Lcom/oplus/aiunit/vision/h3b;", "previewSize", "Lcom/oplus/gallery/cobox/preview/CoBoxView$g;", "getSelectedStyles", "()Lcom/oplus/gallery/cobox/preview/CoBoxView$g;", "selectedStyles", "Lcom/oplus/gallery/cobox/preview/CoBoxView$f;", "getHoveredStyles", "()Lcom/oplus/gallery/cobox/preview/CoBoxView$f;", "hoveredStyles", "Lcom/oplus/gallery/cobox/preview/CoBoxView$d;", "getFocusedStyles", "()Lcom/oplus/gallery/cobox/preview/CoBoxView$d;", "focusedStyles", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "e", "f", "g", "libcobox_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCoBoxView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxView.kt\ncom/oplus/gallery/cobox/preview/CoBoxView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,382:1\n111#2:383\n111#2:384\n111#2:385\n*S KotlinDebug\n*F\n+ 1 CoBoxView.kt\ncom/oplus/gallery/cobox/preview/CoBoxView\n*L\n190#1:383\n204#1:384\n218#1:385\n*E\n"})
/* loaded from: classes8.dex */
public final class CoBoxView extends SurfaceView {
    public static final /* synthetic */ KProperty<Object>[] k = {it1.a(CoBoxView.class, "colorSpec", "getColorSpec()Lcom/oplus/gallery/cobox/preview/ColorSpec;", 0), it1.a(CoBoxView.class, "previewArea", "getPreviewArea()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0)};
    public static final PathInterpolator l = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final yfb f13778a;
    public final sv0 b;
    public boolean c;
    public e d;
    public final sed e;
    public final c f;
    public final b g;
    public final a h;
    public Function2<? super Integer, ? super Integer, Unit> i;
    public Function1<? super tii, Unit> j;

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        public final Paint f13779a;
        public int b;
        @ColorInt
        public int c;

        public a(tii tii, Paint paint) {
            Intrinsics.checkNotNullParameter(tii, "focusedAssetAreaRect");
            Intrinsics.checkNotNullParameter(paint, "focusedAssetAreaOutlinePaint");
            this.f13779a = paint;
        }

        @Override // com.oplus.gallery.cobox.preview.CoBoxView.d
        public final void c(int i) {
            if (this.c != i) {
                this.c = i;
                this.f13779a.setColor(i);
            }
        }

        @Override // com.oplus.gallery.cobox.preview.CoBoxView.d
        public final void e(int i) {
            if (this.b != i) {
                this.b = i;
                this.f13779a.setStrokeWidth((float) i);
            }
        }
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public static final class b implements f {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13780a = false;
        public tii b;
        public final Paint c;
        public int d;
        @ColorInt
        public int e;

        public b(tii tii, Paint paint) {
            Intrinsics.checkNotNullParameter(tii, "hoveredAssetAreaRect");
            Intrinsics.checkNotNullParameter(paint, "hoveredAssetAreaOutlinePaint");
            this.b = tii;
            this.c = paint;
        }

        @Override // com.oplus.gallery.cobox.preview.CoBoxView.f
        public final void b(int i) {
            if (this.d != i) {
                this.d = i;
                this.c.setStrokeWidth((float) i);
            }
        }

        @Override // com.oplus.gallery.cobox.preview.CoBoxView.f
        public final void d(int i) {
            if (this.e != i) {
                this.e = i;
                this.c.setColor(i);
            }
        }
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public static final class c implements g {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13781a = false;
        public tii b;
        public final Paint c;
        public int d;
        @ColorInt
        public int e;

        public c(tii tii, Paint paint) {
            Intrinsics.checkNotNullParameter(tii, "selectedAssetAreaRect");
            Intrinsics.checkNotNullParameter(paint, "selectedAssetAreaOutlinePaint");
            this.b = tii;
            this.c = paint;
        }

        @Override // com.oplus.gallery.cobox.preview.CoBoxView.g
        public final void a(int i) {
            if (this.e != i) {
                this.e = i;
                this.c.setColor(i);
            }
        }

        @Override // com.oplus.gallery.cobox.preview.CoBoxView.g
        public final void f(int i) {
            if (this.d != i) {
                this.d = i;
                this.c.setStrokeWidth((float) i);
            }
        }
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public interface d {
        void c(int i);

        void e(int i);
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public interface e {
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public interface f {
        void b(int i);

        void d(int i);
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public interface g {
        void a(int i);

        void f(int i);
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function2<Integer, Integer, Unit> {
        public static final i INSTANCE = new i();

        public i() {
            super(2);
        }

        public final void invoke(int i, int i2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public static final class j implements SurfaceHolder.Callback2 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoBoxView f13782a;

        public j(CoBoxView coBoxView) {
            this.f13782a = coBoxView;
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            CoBoxView coBoxView = this.f13782a;
            sed sed = coBoxView.e;
            sed.d = i2;
            sed.e = i3;
            coBoxView.getOnPreviewSizeChanged().invoke(Integer.valueOf(i2), Integer.valueOf(i3));
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback2
        public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        }
    }

    /* compiled from: CoBoxView.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function2<tii, tii, Long> {
        final /* synthetic */ CoBoxView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(CoBoxView coBoxView) {
            super(2);
            this.this$0 = coBoxView;
        }

        public final Long invoke(tii tii, tii tii2) {
            Intrinsics.checkNotNullParameter(tii, TypedValues.TransitionType.S_FROM);
            Intrinsics.checkNotNullParameter(tii2, TypedValues.TransitionType.S_TO);
            if (this.this$0.getNeedPreviewAreaChangeAnimation() && !tii.u2() && !tii2.u2()) {
                return Long.valueOf(RangesKt.coerceIn((long) (Math.max(tii.m2() - tii2.m2(), tii.L1() - tii2.L1()) * 0.6f), 150L, 300L));
            }
            return 0L;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CoBoxView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(tii tii) {
        Intrinsics.checkNotNullParameter(tii, "focusedAssetAreaRect");
        this.h.getClass();
        Intrinsics.checkNotNullParameter(tii, "<set-?>");
        postInvalidate();
    }

    public final void b(boolean z, tii tii) {
        Intrinsics.checkNotNullParameter(tii, "hoveredAssetAreaRect");
        b bVar = this.g;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(tii, "<set-?>");
        bVar.b = tii;
        bVar.f13780a = z;
        postInvalidate();
    }

    public final void c(boolean z, tii tii) {
        Intrinsics.checkNotNullParameter(tii, "selectedAssetAreaRect");
        c cVar = this.f;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(tii, "<set-?>");
        cVar.b = tii;
        cVar.f13781a = z;
        postInvalidate();
    }

    public ColorSpec getColorSpec() {
        return (ColorSpec) this.f13778a.getValue(this, k[0]);
    }

    public final d getFocusedStyles() {
        return this.h;
    }

    public final e getGxRunner$libcobox_release() {
        return this.d;
    }

    public final f getHoveredStyles() {
        return this.g;
    }

    public boolean getNeedPreviewAreaChangeAnimation() {
        return this.c;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.tii, kotlin.Unit>, kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.tii, kotlin.Unit> */
    public Function1<tii, Unit> getOnPreviewAreaChanged() {
        return this.j;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, kotlin.Unit> */
    public Function2<Integer, Integer, Unit> getOnPreviewSizeChanged() {
        return this.i;
    }

    public tii getPreviewArea() {
        KProperty<Object> kProperty = k[1];
        sv0 sv0 = this.b;
        sv0.getClass();
        Intrinsics.checkNotNullParameter(kProperty, "property");
        return (tii) sv0.f10091a.a();
    }

    public h3b getPreviewSize() {
        return this.e;
    }

    public final g getSelectedStyles() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        c cVar = this.f;
        if (cVar.f13781a && cVar.d > 0 && !cVar.b.u2() && ((cVar.e >> 24) & 255) != 0) {
            float[] fArr = cVar.b.f8797a;
            canvas.drawRect(fArr[0], fArr[1], fArr[2], fArr[3], cVar.c);
        }
        b bVar = this.g;
        if (bVar.f13780a && bVar.d > 0 && !bVar.b.u2() && ((bVar.e >> 24) & 255) != 0) {
            float[] fArr2 = bVar.b.f8797a;
            canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], bVar.c);
        }
    }

    public void setColorSpec(ColorSpec colorSpec) {
        Intrinsics.checkNotNullParameter(colorSpec, "<set-?>");
        this.f13778a.setValue(this, k[0], colorSpec);
    }

    public final void setGxRunner$libcobox_release(e eVar) {
        this.d = eVar;
    }

    public void setNeedPreviewAreaChangeAnimation(boolean z) {
        this.c = z;
    }

    public void setOnPreviewAreaChanged(Function1<? super tii, Unit> function1) {
        this.j = function1;
    }

    public void setOnPreviewSizeChanged(Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "value");
        if (!Intrinsics.areEqual(this.i, function2)) {
            this.i = function2;
            function2.invoke(Integer.valueOf(getPreviewSize().b()), Integer.valueOf(getPreviewSize().a()));
        }
    }

    public void setPreviewArea(tii tii) {
        Intrinsics.checkNotNullParameter(tii, "<set-?>");
        KProperty<Object> kProperty = k[1];
        sv0 sv0 = this.b;
        sv0.getClass();
        Intrinsics.checkNotNullParameter(kProperty, "property");
        vw0<T> vw0 = sv0.f10091a;
        vw0.b(tii, sv0.b.invoke(vw0.a(), tii).longValue(), sv0.c);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CoBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13778a = zfb.a(ColorSpec.RGBA_8888, new Function1<ColorSpec, Unit>(this) { // from class: com.oplus.gallery.cobox.preview.CoBoxView.h
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ColorSpec colorSpec) {
                invoke(colorSpec);
                return Unit.INSTANCE;
            }

            public final void invoke(ColorSpec colorSpec) {
                Intrinsics.checkNotNullParameter(colorSpec, "p0");
                KProperty<Object>[] kPropertyArr = CoBoxView.k;
                ((CoBoxView) this.receiver).getHolder().setFormat(colorSpec.getBufferFormat$libcobox_release());
            }
        });
        LinkedList linkedList = tii.d;
        tii a2 = tii.b.a();
        zii zii = new zii();
        k kVar = new k(this);
        PathInterpolator pathInterpolator = l;
        Intrinsics.checkNotNullParameter(zii, "evaluator");
        Intrinsics.checkNotNullParameter(kVar, "durationCalculator");
        Intrinsics.checkNotNullParameter(zii, "evaluator");
        this.b = new sv0(new ex3(a2, zii), kVar, pathInterpolator);
        this.e = new sed();
        tii a3 = tii.b.a();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        Unit unit = Unit.INSTANCE;
        this.f = new c(a3, paint);
        tii a4 = tii.b.a();
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        this.g = new b(a4, paint2);
        tii a5 = tii.b.a();
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        this.h = new a(a5, paint3);
        this.i = i.INSTANCE;
        getHolder().addCallback(new j(this));
        setWillNotDraw(false);
    }
}
