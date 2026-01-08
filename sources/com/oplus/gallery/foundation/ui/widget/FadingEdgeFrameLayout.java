package com.oplus.gallery.foundation.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FadingEdgeFrameLayout.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002R*\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R.\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010\"\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR.\u0010*\u001a\u0004\u0018\u00010#2\b\u0010\u0006\u001a\u0004\u0018\u00010#8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/FadingEdgeFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/graphics/Paint;", "", "setUpShader", "", "value", com.baidu.mapauto.auth.net.a.b, "I", "getFadingEdgeWidth", "()I", "setFadingEdgeWidth", "(I)V", "fadingEdgeWidth", "", "b", "Z", "isVerticalFadingEdgeShowed", "()Z", "setVerticalFadingEdgeShowed", "(Z)V", "c", "isHorizontalFadingEdgeShowed", "setHorizontalFadingEdgeShowed", "d", "Ljava/lang/Integer;", "getFadingStartColor", "()Ljava/lang/Integer;", "setFadingStartColor", "(Ljava/lang/Integer;)V", "fadingStartColor", "e", "getFadingEndColor", "setFadingEndColor", "fadingEndColor", "Landroid/graphics/Xfermode;", "f", "Landroid/graphics/Xfermode;", "getXfermode", "()Landroid/graphics/Xfermode;", "setXfermode", "(Landroid/graphics/Xfermode;)V", "xfermode", "g", "Lkotlin/Lazy;", "getFadingPaint", "()Landroid/graphics/Paint;", "fadingPaint", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFadingEdgeFrameLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FadingEdgeFrameLayout.kt\ncom/oplus/gallery/foundation/ui/widget/FadingEdgeFrameLayout\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,297:1\n233#2,3:298\n30#3,7:301\n30#3,7:308\n*S KotlinDebug\n*F\n+ 1 FadingEdgeFrameLayout.kt\ncom/oplus/gallery/foundation/ui/widget/FadingEdgeFrameLayout\n*L\n167#1:298,3\n230#1:301,7\n249#1:308,7\n*E\n"})
/* loaded from: classes9.dex */
public final class FadingEdgeFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public volatile int f14031a;
    public volatile boolean b;
    public volatile boolean c;
    @ColorInt
    public Integer d;
    @ColorInt
    public Integer e;
    public Xfermode f;
    public final Lazy g;
    public final Map<Integer, Function0<Unit>> h;

    /* compiled from: FadingEdgeFrameLayout.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ FadingEdgeFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FadingEdgeFrameLayout fadingEdgeFrameLayout) {
            super(0);
            this.this$0 = fadingEdgeFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.setHorizontalFadingEdgeShowed(false);
            this.this$0.setVerticalFadingEdgeShowed(false);
        }
    }

    /* compiled from: FadingEdgeFrameLayout.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ FadingEdgeFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FadingEdgeFrameLayout fadingEdgeFrameLayout) {
            super(0);
            this.this$0 = fadingEdgeFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.setHorizontalFadingEdgeShowed(true);
            this.this$0.setVerticalFadingEdgeShowed(false);
        }
    }

    /* compiled from: FadingEdgeFrameLayout.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ FadingEdgeFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(FadingEdgeFrameLayout fadingEdgeFrameLayout) {
            super(0);
            this.this$0 = fadingEdgeFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.setHorizontalFadingEdgeShowed(false);
            this.this$0.setVerticalFadingEdgeShowed(true);
        }
    }

    /* compiled from: FadingEdgeFrameLayout.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ FadingEdgeFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(FadingEdgeFrameLayout fadingEdgeFrameLayout) {
            super(0);
            this.this$0 = fadingEdgeFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.setHorizontalFadingEdgeShowed(true);
            this.this$0.setVerticalFadingEdgeShowed(true);
        }
    }

    /* compiled from: FadingEdgeFrameLayout.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Paint> {
        final /* synthetic */ FadingEdgeFrameLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(FadingEdgeFrameLayout fadingEdgeFrameLayout) {
            super(0);
            this.this$0 = fadingEdgeFrameLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint();
            FadingEdgeFrameLayout fadingEdgeFrameLayout = this.this$0;
            paint.setStyle(Paint.Style.FILL);
            paint.setXfermode(fadingEdgeFrameLayout.getXfermode());
            return paint;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FadingEdgeFrameLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Paint getFadingPaint() {
        return (Paint) this.g.getValue();
    }

    private final void setUpShader(Paint paint) {
        Integer num = this.d;
        Integer num2 = this.e;
        if (this.f14031a > 0 && num != null && num2 != null) {
            paint.setShader(new LinearGradient(0.0f, 0.0f, (float) this.f14031a, 0.0f, num2.intValue(), num.intValue(), Shader.TileMode.MIRROR));
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchDraw(Canvas canvas) {
        int save;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (this.f14031a > 0) {
            if (this.c) {
                float f = (float) this.f14031a;
                save = canvas.save();
                try {
                    canvas.drawRect(0.0f, 0.0f, f, (float) canvas.getHeight(), getFadingPaint());
                    canvas.rotate(180.0f);
                    canvas.translate(-((float) canvas.getWidth()), -((float) canvas.getHeight()));
                    canvas.drawRect(0.0f, 0.0f, f, (float) canvas.getHeight(), getFadingPaint());
                } finally {
                }
            }
            if (this.b) {
                float f2 = (float) this.f14031a;
                save = canvas.save();
                try {
                    canvas.translate((float) canvas.getWidth(), 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawRect(0.0f, 0.0f, f2, (float) canvas.getWidth(), getFadingPaint());
                    canvas.rotate(180.0f);
                    canvas.translate(-((float) canvas.getHeight()), -((float) canvas.getWidth()));
                    canvas.drawRect(0.0f, 0.0f, f2, (float) canvas.getWidth(), getFadingPaint());
                } finally {
                }
            }
        }
    }

    public final int getFadingEdgeWidth() {
        return this.f14031a;
    }

    public final Integer getFadingEndColor() {
        return this.e;
    }

    public final Integer getFadingStartColor() {
        return this.d;
    }

    public final Xfermode getXfermode() {
        return this.f;
    }

    public final void setFadingEdgeWidth(int i) {
        if (this.f14031a != i) {
            this.f14031a = i;
            setUpShader(getFadingPaint());
        }
    }

    public final void setFadingEndColor(Integer num) {
        if (!Intrinsics.areEqual(this.e, num)) {
            this.e = num;
            setUpShader(getFadingPaint());
        }
    }

    public final void setFadingStartColor(Integer num) {
        if (!Intrinsics.areEqual(this.d, num)) {
            this.d = num;
            setUpShader(getFadingPaint());
        }
    }

    public final void setHorizontalFadingEdgeShowed(boolean z) {
        this.c = z;
    }

    public final void setVerticalFadingEdgeShowed(boolean z) {
        this.b = z;
    }

    public final void setXfermode(Xfermode xfermode) {
        if (!Intrinsics.areEqual(this.f, xfermode)) {
            this.f = xfermode;
            getFadingPaint().setXfermode(xfermode);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FadingEdgeFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FadingEdgeFrameLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FadingEdgeFrameLayout(android.content.Context r6, android.util.AttributeSet r7, int r8, int r9) {
        /*
            r5 = this;
            r0 = r9 & 2
            if (r0 == 0) goto L_0x0005
            r7 = 0
        L_0x0005:
            r9 = r9 & 4
            r0 = 0
            if (r9 == 0) goto L_0x000b
            r8 = r0
        L_0x000b:
            java.lang.String r9 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r9)
            r5.<init>(r6, r7, r8, r0)
            android.graphics.PorterDuffXfermode r9 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_IN
            r9.<init>(r1)
            r5.f = r9
            com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$e r9 = new com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$e
            r9.<init>(r5)
            kotlin.Lazy r9 = kotlin.LazyKt.lazy(r9)
            r5.g = r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$a r1 = new com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$a
            r1.<init>(r5)
            kotlin.Pair r9 = kotlin.TuplesKt.to(r9, r1)
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$b r2 = new com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$b
            r2.<init>(r5)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$c r3 = new com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$c
            r3.<init>(r5)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r3)
            r3 = 3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$d r4 = new com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout$d
            r4.<init>(r5)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r4)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r9, r1, r2, r3}
            java.util.Map r9 = kotlin.collections.MapsKt.mapOf(r9)
            r5.h = r9
            int[] r1 = com.oplus.gallery.foundation.ui.R$styleable.FadingEdgeFrameLayout
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r1, r8, r0)
            java.lang.String r7 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            int r7 = com.oplus.gallery.foundation.ui.R$styleable.FadingEdgeFrameLayout_fadingEdgeStyle
            java.lang.String r7 = r6.getString(r7)
            if (r7 == 0) goto L_0x008e
            int r7 = java.lang.Integer.parseInt(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r7 = r9.get(r7)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            if (r7 == 0) goto L_0x008e
            r7.invoke()
        L_0x008e:
            int r7 = com.oplus.gallery.foundation.ui.R$styleable.FadingEdgeFrameLayout_fadingEdgeWidth
            int r7 = r6.getDimensionPixelOffset(r7, r0)
            r5.setFadingEdgeWidth(r7)
            int r7 = com.oplus.gallery.foundation.ui.R$styleable.FadingEdgeFrameLayout_fadingStartColor
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r7 = r6.getColor(r7, r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.setFadingStartColor(r7)
            int r7 = com.oplus.gallery.foundation.ui.R$styleable.FadingEdgeFrameLayout_fadingEndColor
            int r7 = r6.getColor(r7, r0)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.setFadingEndColor(r7)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r6.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.widget.FadingEdgeFrameLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
