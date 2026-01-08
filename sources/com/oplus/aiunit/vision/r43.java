package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.oplus.aiunit.vision.h92;
import com.oplus.aiunit.vision.hqk;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: CaptionTextDrawable.kt */
@SourceDebugExtension({"SMAP\nCaptionTextDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionTextDrawable.kt\ncom/oplus/gallery/photoeditor/editingvvm/border/caption/CaptionTextDrawable\n+ 2 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,284:1\n30#2,7:285\n*S KotlinDebug\n*F\n+ 1 CaptionTextDrawable.kt\ncom/oplus/gallery/photoeditor/editingvvm/border/caption/CaptionTextDrawable\n*L\n235#1:285,7\n*E\n"})
/* loaded from: classes10.dex */
public final class r43 extends com.oplus.gallery.photoeditor.common.drawable.d {
    public final h92 f0;
    public hqk.a g0;
    public final Lazy h0 = LazyKt.lazy(e.INSTANCE);
    public final Lazy i0 = LazyKt.lazy(new f(this));
    public final Lazy j0 = LazyKt.lazy(new b(this));
    public final Lazy k0 = LazyKt.lazy(new a(this));
    public final Lazy l0 = LazyKt.lazy(new i(this));
    public final Lazy m0 = LazyKt.lazy(new c(this));
    public final Lazy n0 = LazyKt.lazy(new h(this));
    public final Lazy o0 = LazyKt.lazy(new g(this));
    public final Lazy p0 = LazyKt.lazy(new j(this));
    public final Lazy q0 = LazyKt.lazy(new d(this));
    public final TextPaint r0 = new TextPaint();

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            h92 h92 = this.this$0.f0;
            float f = h92.f.c;
            int roundToInt = MathKt.roundToInt(h92.d * f);
            kg8.e("CaptionTextDrawable", "[calculateTextSize] textSize: " + roundToInt + " origin:" + f, null);
            return Integer.valueOf(roundToInt);
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            h92 h92 = this.this$0.f0;
            return Integer.valueOf(MathKt.roundToInt(h92.d * h92.e));
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            r43 r43 = this.this$0;
            h92 h92 = r43.f0;
            h92.a aVar = h92.f;
            float f = aVar.g;
            float f2 = (float) 2;
            float f3 = ((float) h92.b) - (aVar.e * f2);
            int Q = r43.Q(r43);
            String G = this.this$0.G();
            Paint paint = this.this$0.f;
            Intrinsics.checkNotNull(paint, "null cannot be cast to non-null type android.text.TextPaint");
            int roundToInt = MathKt.roundToInt((float) Math.ceil((double) ((f * f2 * this.this$0.f0.d) + Layout.getDesiredWidth(G, (TextPaint) paint))));
            int min = Math.min(roundToInt, Q);
            StringBuilder a2 = bl2.a("[defDrawableWidth] maxWidth: ", Q, " calculateWidth: ", roundToInt, " originWidth:");
            a2.append(f3);
            a2.append(" width:");
            a2.append(min);
            kg8.e("CaptionTextDrawable", a2.toString(), null);
            return Integer.valueOf(min);
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            h92 h92 = this.this$0.f0;
            return Integer.valueOf(MathKt.roundToInt(h92.f.h * h92.d));
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return bq4.i("market_name", null);
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<InputFilter> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        /* access modifiers changed from: private */
        public static final CharSequence invoke$lambda$0(r43 r43, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            TextPaint textPaint;
            Intrinsics.checkNotNullParameter(r43, "this$0");
            int Q = r43.Q(r43);
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) spanned);
            sb.append(charSequence);
            Paint paint = r43.f;
            if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            } else {
                textPaint = null;
            }
            if (com.oplus.gallery.photoeditor.common.drawable.d.N(sb, textPaint, Q).getLineCount() > 2) {
                return "";
            }
            return charSequence;
        }

        @Override // kotlin.jvm.functions.Function0
        public final InputFilter invoke() {
            return new t43(this.this$0);
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Float> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            h92 h92 = this.this$0.f0;
            return Float.valueOf(h92.f.g * h92.d);
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Float> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            h92 h92 = this.this$0.f0;
            return Float.valueOf(h92.d * h92.f.i);
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            h92 h92 = this.this$0.f0;
            return Integer.valueOf(MathKt.roundToInt(h92.d * h92.f.f));
        }
    }

    /* compiled from: CaptionTextDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Float> {
        final /* synthetic */ r43 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(r43 r43) {
            super(0);
            this.this$0 = r43;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            h92 h92 = this.this$0.f0;
            return Float.valueOf((-h92.f.d) * h92.d);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r43(Context context, EditableDrawable.DrawableType drawableType, Matrix matrix, String str, h92 h92) {
        super(context, ColorSizeEntry$ColorEntry.WHITE, ColorSizeEntry$ColorEntry.TRANSPARENT, drawableType, matrix, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawableType, "type");
        Intrinsics.checkNotNullParameter(matrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(str, "defaultText");
        Intrinsics.checkNotNullParameter(h92, "captionConfig");
        this.f0 = h92;
    }

    public static final int Q(r43 r43) {
        h92 h92 = r43.f0;
        float f2 = h92.g;
        if (f2 > 0.0f) {
            return (int) (f2 * ((float) ((Number) r43.k0.getValue()).intValue()));
        }
        float f3 = (((float) h92.b) - (h92.f.e * ((float) 2))) * h92.d;
        float f4 = f3 / r43.D;
        h92.g = f4;
        StringBuilder a2 = d0f.a("[getMaxWidth] text length one line: ", f4, " width:", f3, " mCalculatedTextSize:");
        a2.append(r43.D);
        kg8.e("CaptionTextDrawable", a2.toString(), null);
        return (int) f3;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.c, com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void A(PointF[] pointFArr, PointF pointF, PointF pointF2, PointF pointF3) {
        if (pointFArr == null || pointFArr.length < 4) {
            PointF pointF4 = EditableDrawable.y;
            if (pointF != null) {
                pointF.set(pointF4);
            }
            if (pointF2 != null) {
                pointF2.set(pointF4);
            }
            if (pointF3 != null) {
                pointF3.set(pointF4);
                return;
            }
            return;
        }
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        for (int i2 = 0; i2 < 4; i2++) {
            PointF pointF5 = pointFArr[i2];
            if (pointF5 != null) {
                f2 = Math.min(f2, pointF5.y);
            }
            PointF pointF6 = pointFArr[i2];
            if (pointF6 != null) {
                f3 = Math.max(f3, pointF6.x);
            }
        }
        if (pointF != null) {
            pointF.set(f3, f2);
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d
    public final int C(int i2, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "textRect");
        return ((Number) this.j0.getValue()).intValue();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d
    public final int D(int i2) {
        return ((Number) this.m0.getValue()).intValue();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d
    public final String H(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R$string.picture_editor_text_border_movie_caption_hint);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d
    public final InputFilter I() {
        return (InputFilter) this.i0.getValue();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d
    public final int K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((Number) this.l0.getValue()).intValue();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d
    public final int L(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((Number) this.k0.getValue()).intValue();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d
    public final void M() {
        super.M();
        h92 h92 = this.f0;
        float f2 = h92.d;
        h92.a aVar = h92.f;
        TextPaint textPaint = this.r0;
        textPaint.setAntiAlias(true);
        textPaint.setColor(-1);
        textPaint.setAlpha(179);
        textPaint.setTextSize(this.D);
        textPaint.setShadowLayer(aVar.m * f2, 0.0f, aVar.l * f2, this.f14681a.getColor(R$color.picture3d_editor_border_caption_shadow_color));
    }

    public final void R(Canvas canvas) {
        Lazy lazy = this.h0;
        h92 h92 = this.f0;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int save = canvas.save();
        try {
            float f2 = h92.d;
            h92.a aVar = h92.f;
            float f3 = aVar.j * f2;
            float f4 = aVar.k * f2;
            String str = (String) lazy.getValue();
            TextPaint textPaint = this.r0;
            float ceil = (float) Math.ceil((double) Layout.getDesiredWidth(str, textPaint));
            float f5 = (this.m.f().right - ceil) - f3;
            float a2 = kk.a(h92.e, f2, this.m.f().top, f4);
            StaticLayout N = com.oplus.gallery.photoeditor.common.drawable.d.N((String) lazy.getValue(), textPaint, MathKt.roundToInt(ceil));
            canvas.translate(f5, a2);
            N.draw(canvas);
        } finally {
            canvas.restoreToCount(save);
        }
    }

    public final int S() {
        return ((Number) this.q0.getValue()).intValue();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d, com.oplus.aiunit.vision.hqk.a
    public final void a(String str) {
        super.a(str);
        if (str != null) {
            this.f0.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.d, com.oplus.aiunit.vision.hqk.a
    public final void e(String str) {
        super.e(str);
        hqk.a aVar = this.g0;
        if (aVar != null) {
            aVar.e(str);
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void f(float f2, float f3, Drawable drawable, Canvas canvas) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int roundToInt = MathKt.roundToInt(f2 - (((float) S()) / 2.0f));
        int roundToInt2 = MathKt.roundToInt(f3 - (((float) S()) / 2.0f));
        drawable.setBounds(roundToInt, roundToInt2, S() + roundToInt, S() + roundToInt2);
        drawable.draw(canvas);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final float i() {
        return ((Number) this.o0.getValue()).floatValue();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final float l() {
        return ((Number) this.n0.getValue()).floatValue();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final float n() {
        return ((Number) this.p0.getValue()).floatValue();
    }
}
