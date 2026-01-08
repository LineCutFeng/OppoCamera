package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.SizeF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.i49;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.waf;
import com.oplus.aiunit.vision.xsk;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GifSynthesisPreviewView.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ui/GifSynthesisPreviewView;", "Landroid/widget/FrameLayout;", "Landroid/graphics/Bitmap;", "bitmap", "", "setPreviewContent$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "(Landroid/graphics/Bitmap;)V", "setPreviewContent", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GifSynthesisPreviewView extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public final ImageView c;
    public final GifSynthesisRatioMaskView d;
    public float f;
    public Integer i;
    public Integer j;

    /* renamed from: a  reason: collision with root package name */
    public final RectF f15276a = new RectF();
    public final RectF b = new RectF();
    public float e = 1.0f;
    public OperateMode g = OperateMode.APPLY;
    public ClipRatio h = ClipRatio.RATIO_ORIGINAL;
    public final waf k = new waf(this, 1);

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15277a;

        static {
            int[] iArr = new int[OperateMode.values().length];
            try {
                iArr[OperateMode.APPLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperateMode.CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperateMode.EDIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15277a = iArr;
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ GifSynthesisPreviewView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GifSynthesisPreviewView gifSynthesisPreviewView) {
            super(0);
            this.this$0 = gifSynthesisPreviewView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calculateFitRectAndContentScaleInContainer originViewPortRect.isEmpty=" + this.this$0.b;
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ClipRatio $clipRatio;
        final /* synthetic */ RectF $fitRect;
        final /* synthetic */ float $targetContentScaleFactor;
        final /* synthetic */ RectF $targetRatioRectInOriginViewPortRect;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ClipRatio clipRatio, RectF rectF, RectF rectF2, float f) {
            super(0);
            this.$clipRatio = clipRatio;
            this.$fitRect = rectF;
            this.$targetRatioRectInOriginViewPortRect = rectF2;
            this.$targetContentScaleFactor = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calculateFitRectAndContentScaleInContainer clipRatio=" + this.$clipRatio + " \n fitRect=" + this.$fitRect + " targetRectInOriginViewPortRect=" + this.$targetRatioRectInOriginViewPortRect + " \ntargetContentScaleFactor=" + this.$targetContentScaleFactor;
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isHeightChanged;
        final /* synthetic */ boolean $isWidthChanged;
        final /* synthetic */ GifSynthesisPreviewView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, boolean z2, GifSynthesisPreviewView gifSynthesisPreviewView) {
            super(0);
            this.$isWidthChanged = z;
            this.$isHeightChanged = z2;
            this.this$0 = gifSynthesisPreviewView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "OnLayoutChangeListener isWidthChanged=" + this.$isWidthChanged + " isHeightChanged=" + this.$isHeightChanged + " resOriginWidth=" + this.this$0.i + " resOriginHeight=" + this.this$0.j + " lastDisplayRatioMode=" + this.this$0.g + " lastDisplayRatio=" + this.this$0.h;
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[resetPreviewContentSize] res w&h not changed.";
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function2<RectF, Float, Unit> {
        final /* synthetic */ Ref.ObjectRef<RectF> $targetVisibleRect;
        final /* synthetic */ GifSynthesisPreviewView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.ObjectRef<RectF> objectRef, GifSynthesisPreviewView gifSynthesisPreviewView) {
            super(2);
            this.$targetVisibleRect = objectRef;
            this.this$0 = gifSynthesisPreviewView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF, Float f) {
            invoke(rectF, f.floatValue());
            return Unit.INSTANCE;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: android.graphics.RectF */
        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(RectF rectF, float f) {
            Intrinsics.checkNotNullParameter(rectF, "fitRect");
            this.$targetVisibleRect.element = rectF;
            if (!(f == 1.0f)) {
                this.this$0.c.setScaleX(f);
                this.this$0.c.setScaleY(f);
            }
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $h;
        final /* synthetic */ int $resHeight;
        final /* synthetic */ int $resWidth;
        final /* synthetic */ RectF $viewPortRect;
        final /* synthetic */ int $w;
        final /* synthetic */ GifSynthesisPreviewView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, int i2, GifSynthesisPreviewView gifSynthesisPreviewView, int i3, int i4, RectF rectF) {
            super(0);
            this.$resWidth = i;
            this.$resHeight = i2;
            this.this$0 = gifSynthesisPreviewView;
            this.$w = i3;
            this.$h = i4;
            this.$viewPortRect = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resetPreviewContentSize resWidth=" + this.$resWidth + " resHeight=" + this.$resHeight + " width=" + this.this$0.getWidth() + " height=" + this.this$0.getHeight() + " fitW=" + this.$w + " fitH=" + this.$h + " viewPortRect=" + this.$viewPortRect;
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setPreviewContent] bitmap is recycled.";
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function2<RectF, Float, Unit> {
        final /* synthetic */ Ref.FloatRef $targetContentScaleFactor;
        final /* synthetic */ RectF $targetRatioRect;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(RectF rectF, Ref.FloatRef floatRef) {
            super(2);
            this.$targetRatioRect = rectF;
            this.$targetContentScaleFactor = floatRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF, Float f) {
            invoke(rectF, f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF, float f) {
            Intrinsics.checkNotNullParameter(rectF, "fitRect");
            this.$targetRatioRect.set(rectF);
            this.$targetContentScaleFactor.element = f;
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ ClipRatio $clipRatio;
        final /* synthetic */ OperateMode $mode;
        final /* synthetic */ RectF $originRect;
        final /* synthetic */ Ref.FloatRef $targetContentScaleFactor;
        final /* synthetic */ GifSynthesisPreviewView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(OperateMode operateMode, ClipRatio clipRatio, GifSynthesisPreviewView gifSynthesisPreviewView, Ref.FloatRef floatRef, RectF rectF) {
            super(0);
            this.$mode = operateMode;
            this.$clipRatio = clipRatio;
            this.this$0 = gifSynthesisPreviewView;
            this.$targetContentScaleFactor = floatRef;
            this.$originRect = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updatePreviewDisplayRatio mode=" + this.$mode + " clipRatio=" + this.$clipRatio + " width=" + this.this$0.getWidth() + " height=" + this.this$0.getHeight() + " \nscale=" + this.$targetContentScaleFactor.element + " originRect=" + this.$originRect;
        }
    }

    /* compiled from: GifSynthesisPreviewView.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ ClipRatio $clipRatio;
        final /* synthetic */ RectF $fitRect;
        final /* synthetic */ OperateMode $mode;
        final /* synthetic */ RectF $originRect;
        final /* synthetic */ Ref.FloatRef $targetGridAlpha;
        final /* synthetic */ RectF $targetRatioRect;
        final /* synthetic */ GifSynthesisPreviewView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(OperateMode operateMode, ClipRatio clipRatio, GifSynthesisPreviewView gifSynthesisPreviewView, RectF rectF, Ref.FloatRef floatRef, RectF rectF2, RectF rectF3) {
            super(0);
            this.$mode = operateMode;
            this.$clipRatio = clipRatio;
            this.this$0 = gifSynthesisPreviewView;
            this.$targetRatioRect = rectF;
            this.$targetGridAlpha = floatRef;
            this.$fitRect = rectF2;
            this.$originRect = rectF3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updatePreviewDisplayRatio mode=" + this.$mode + " clipRatio=" + this.$clipRatio + " width=" + this.this$0.getWidth() + " height=" + this.this$0.getHeight() + "\n targetRatioRect=" + this.$targetRatioRect + " targetGridAlpha=" + this.$targetGridAlpha.element + " \nfitRect=" + this.$fitRect + " originRect=" + this.$originRect;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GifSynthesisPreviewView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setBackgroundColor(imageView.getResources().getColor(R$color.picture3d_editor_background_editable, null));
        this.c = imageView;
        GifSynthesisRatioMaskView gifSynthesisRatioMaskView = new GifSynthesisRatioMaskView(context);
        this.d = gifSynthesisRatioMaskView;
        addView(imageView, new FrameLayout.LayoutParams(-1, -1, 17));
        addView(gifSynthesisRatioMaskView, new FrameLayout.LayoutParams(-1, -1));
    }

    public static RectF b(RectF rectF, ClipRatio clipRatio, Float f2) {
        if (rectF.isEmpty()) {
            kg8.o("GifSynthesisPreviewView", "getClipRatioRect containerRect.isEmpty : " + rectF, null);
            return rectF;
        }
        float width = rectF.width();
        float height = rectF.height();
        float value = clipRatio.getValue();
        if (Float.isNaN(value)) {
            if (f2 != null) {
                value = f2.floatValue();
            } else {
                value = rectF.width() / rectF.height();
            }
        }
        SizeF a2 = xsk.a(new SizeF(width, height), value);
        float width2 = a2.getWidth();
        float height2 = a2.getHeight();
        float f3 = ((width - width2) * 0.5f) + rectF.left;
        float f4 = ((height - height2) * 0.5f) + rectF.top;
        return new RectF(f3, f4, width2 + f3, height2 + f4);
    }

    public final void a(ClipRatio clipRatio, Function2<? super RectF, ? super Float, Unit> function2) {
        RectF rectF = this.b;
        if (rectF.isEmpty()) {
            kg8.P("GifSynthesisPreviewView", null, new b(this), 2);
            return;
        }
        RectF b2 = b(new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight()), clipRatio, Float.valueOf(rectF.width() / rectF.height()));
        RectF b3 = b(rectF, clipRatio, null);
        float width = b2.width() / b3.width();
        kg8.i("GifSynthesisPreviewView", new c(clipRatio, b2, b3, width), 2);
        function2.invoke(b2, Float.valueOf(width));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v12, resolved type: android.graphics.RectF */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.graphics.RectF, T] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(int r11, int r12, boolean r13) {
        /*
            r10 = this;
            java.lang.Integer r0 = r10.i
            if (r0 != 0) goto L_0x0005
            goto L_0x0019
        L_0x0005:
            int r0 = r0.intValue()
            if (r0 != r11) goto L_0x0019
            java.lang.Integer r0 = r10.j
            if (r0 != 0) goto L_0x0010
            goto L_0x0019
        L_0x0010:
            int r0 = r0.intValue()
            if (r0 == r12) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r0 = 0
            goto L_0x001a
        L_0x0019:
            r0 = 1
        L_0x001a:
            r1 = 2
            java.lang.String r2 = "GifSynthesisPreviewView"
            if (r0 != 0) goto L_0x0027
            if (r13 != 0) goto L_0x0027
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView$e r10 = com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView.e.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r2, r10, r1)
            return
        L_0x0027:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            r10.i = r13
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r10.j = r13
            android.util.Size r13 = new android.util.Size
            int r0 = r10.getWidth()
            int r3 = r10.getHeight()
            r13.<init>(r0, r3)
            android.util.SizeF r13 = com.oplus.aiunit.vision.xsk.h(r13)
            float r0 = (float) r11
            float r3 = (float) r12
            float r0 = r0 / r3
            android.util.SizeF r13 = com.oplus.aiunit.vision.xsk.a(r13, r0)
            android.util.Size r13 = com.oplus.aiunit.vision.xsk.g(r13)
            int r7 = r13.getWidth()
            int r8 = r13.getHeight()
            android.widget.ImageView r13 = r10.c
            android.view.ViewGroup$LayoutParams r0 = r13.getLayoutParams()
            if (r0 == 0) goto L_0x0064
            r0.width = r7
            r0.height = r8
            goto L_0x006b
        L_0x0064:
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r3 = 17
            r0.<init>(r7, r8, r3)
        L_0x006b:
            r13.setLayoutParams(r0)
            int r13 = r10.getWidth()
            int r13 = r13 - r7
            float r13 = (float) r13
            r0 = 1056964608(0x3f000000, float:0.5)
            float r13 = r13 * r0
            int r3 = r10.getHeight()
            int r3 = r3 - r8
            float r3 = (float) r3
            float r3 = r3 * r0
            float r0 = (float) r7
            float r0 = r0 + r13
            float r4 = (float) r8
            float r4 = r4 + r3
            android.graphics.RectF r9 = new android.graphics.RectF
            r9.<init>(r13, r3, r0, r4)
            android.graphics.RectF r13 = r10.b
            r13.set(r9)
            kotlin.jvm.internal.Ref$ObjectRef r13 = new kotlin.jvm.internal.Ref$ObjectRef
            r13.<init>()
            r13.element = r9
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio r0 = r10.h
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio r3 = com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio.RATIO_ORIGINAL
            if (r0 == r3) goto L_0x00a1
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView$f r3 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView$f
            r3.<init>(r13, r10)
            r10.a(r0, r3)
        L_0x00a1:
            android.graphics.RectF r0 = r10.f15276a
            T r13 = r13.element
            android.graphics.RectF r13 = (android.graphics.RectF) r13
            r0.set(r13)
            r13 = 0
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisRatioMaskView r3 = r10.d
            r3.c(r13, r0)
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView$g r13 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView$g
            r3 = r13
            r4 = r11
            r5 = r12
            r6 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.oplus.aiunit.vision.kg8.i(r2, r13, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView.c(int, int, boolean):void");
    }

    public final void d(OperateMode operateMode, ClipRatio clipRatio) {
        Ref.FloatRef floatRef;
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(clipRatio, "clipRatio");
        RectF rectF = this.f15276a;
        RectF rectF2 = new RectF(rectF);
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        Ref.FloatRef floatRef3 = new Ref.FloatRef();
        floatRef3.element = 1.0f;
        RectF rectF3 = new RectF();
        int i2 = a.f15277a[operateMode.ordinal()];
        if (i2 == 1 || i2 == 2) {
            floatRef = floatRef2;
            a(clipRatio, new i(rectF3, floatRef3));
            kg8.i("GifSynthesisPreviewView", new j(operateMode, clipRatio, this, floatRef3, rectF2), 2);
        } else if (i2 != 3) {
            floatRef = floatRef2;
        } else {
            if (this.g != OperateMode.EDIT) {
                float f2 = floatRef2.element;
                this.f = f2;
                this.d.c(f2, rectF);
            }
            floatRef2.element = 1.0f;
            RectF b2 = b(this.b, clipRatio, null);
            rectF3.set(b2);
            floatRef = floatRef2;
            kg8.i("GifSynthesisPreviewView", new k(operateMode, clipRatio, this, rectF3, floatRef2, b2, rectF2), 2);
        }
        float f3 = floatRef3.element;
        float f4 = floatRef.element;
        float f5 = this.e;
        this.e = f3;
        float f6 = this.f;
        this.f = f4;
        i49 i49 = new i49(f5, f3, this, rectF2, rectF3, f6, f4);
        i49.setDuration(200);
        startAnimation(i49);
        this.g = operateMode;
        this.h = clipRatio;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        addOnLayoutChangeListener(this.k);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.k);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final void setPreviewContent$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            kg8.P("GifSynthesisPreviewView", null, h.INSTANCE, 2);
        } else {
            this.c.setImageBitmap(bitmap);
        }
    }
}
