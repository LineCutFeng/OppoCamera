package com.oplus.gallery.photoeditor.editingvvm.ailogo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tue;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$font;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: AILogoView.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001-B\u001d\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R#\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\r0\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010&\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00128\u0006@FX\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018¨\u0006."}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "onClickListener", "", "setCloseButtonClickEvent", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "getLogoText", "()Landroid/widget/TextView;", "logoText", "Landroid/widget/ImageView;", "c", "getCloseButton", "()Landroid/widget/ImageView;", "closeButton", "", "d", "I", "getLogoGravity", "()I", "setLogoGravity", "(I)V", "logoGravity", "", "e", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getLogoAlpha", "()F", "setLogoAlpha", "(F)V", "logoAlpha", "value", "f", "getLogoTextSize", "setLogoTextSize", "logoTextSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAILogoView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AILogoView.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoView\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n344#2,3:291\n344#2,3:294\n1#3:297\n*S KotlinDebug\n*F\n+ 1 AILogoView.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoView\n*L\n110#1:291,3\n151#1:294,3\n*E\n"})
/* loaded from: classes10.dex */
public final class AILogoView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final int f14753a;
    public final Lazy b;
    public final Lazy c;
    public int d;
    public float e;
    public int f;

    /* compiled from: AILogoView.kt */
    @SourceDebugExtension({"SMAP\nAILogoView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AILogoView.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoView$AlignTextImageSpan\n+ 2 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,290:1\n30#2,7:291\n*S KotlinDebug\n*F\n+ 1 AILogoView.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoView$AlignTextImageSpan\n*L\n226#1:291,7\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends ImageSpan {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX INFO: finally extract failed */
        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
            Unit unit;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                int save = canvas.save();
                try {
                    canvas.translate(f, (float) (i5 - drawable.getBounds().bottom));
                    drawable.draw(canvas);
                    canvas.restore();
                    canvas.restoreToCount(save);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    canvas.restoreToCount(save);
                    throw th;
                }
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("AlignTextImageSpan", "draw, getDrawable return null", null);
                super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
            }
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
            Drawable drawable = getDrawable();
            if (drawable == null) {
                return super.getSize(paint, charSequence, i, i2, fontMetricsInt);
            }
            if (fontMetricsInt != null) {
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float height = (((float) drawable.getBounds().height()) - (fontMetrics.descent - fontMetrics.ascent)) / ((float) 2);
                int i3 = (int) (fontMetrics.ascent - height);
                fontMetricsInt.ascent = i3;
                fontMetricsInt.top = i3;
                int i4 = (int) (fontMetrics.descent + height);
                fontMetricsInt.bottom = i4;
                fontMetricsInt.descent = i4;
            }
            return drawable.getBounds().width();
        }
    }

    /* compiled from: AILogoView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<ImageView> {
        final /* synthetic */ AILogoView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AILogoView aILogoView) {
            super(0);
            this.this$0 = aILogoView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.logo_close_button);
        }
    }

    /* compiled from: AILogoView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<TextView> {
        final /* synthetic */ Context $context;
        final /* synthetic */ AILogoView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AILogoView aILogoView, Context context) {
            super(0);
            this.this$0 = aILogoView;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = (TextView) this.this$0.findViewById(R$id.logo_text);
            textView.setTypeface(Typeface.create(this.$context.getResources().getFont(R$font.sans_number_regular), 500, false));
            textView.setShadowLayer(0.75f, 0.0f, 0.23f, R$color.photo_editor_ai_best_take_face_frame_shadow_color);
            return textView;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AILogoView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ImageView getCloseButton() {
        return (ImageView) this.c.getValue();
    }

    private final TextView getLogoText() {
        return (TextView) this.b.getValue();
    }

    public final void a(Bitmap bitmap, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "outBitmap");
        Canvas canvas = new Canvas(bitmap);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        Rect rect = new Rect();
        float min = (float) Math.min(bitmap.getWidth(), bitmap.getHeight());
        float f2 = 0.04f * min;
        float width = (min * 0.42f) / ((float) getWidth());
        float coerceIn = RangesKt.coerceIn(f, Math.min(f2 / ((float) getLogoText().getHeight()), width), width);
        RectF rectF = new RectF(0.0f, 0.0f, ((float) bitmap.getWidth()) / coerceIn, ((float) bitmap.getHeight()) / coerceIn);
        int i = this.d;
        int width2 = getLogoText().getWidth();
        int height = getLogoText().getHeight();
        Rect a2 = tue.a(rectF);
        int i2 = this.f14753a;
        Gravity.apply(i, width2, height, a2, i2, i2, rect, getLayoutDirection());
        canvas.scale(coerceIn, coerceIn);
        canvas.translate((float) rect.left, (float) rect.top);
        getLogoText().draw(canvas);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0056 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.text.SpannableString] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(float r12, android.graphics.RectF r13) {
        /*
        // Method dump skipped, instructions count: 310
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoView.b(float, android.graphics.RectF):void");
    }

    public final float getLogoAlpha() {
        return this.e;
    }

    public final int getLogoGravity() {
        return this.d;
    }

    public final int getLogoTextSize() {
        return this.f;
    }

    public final void setCloseButtonClickEvent(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        getCloseButton().setOnClickListener(onClickListener);
    }

    public final void setLogoAlpha(float f) {
        this.e = f;
    }

    public final void setLogoGravity(int i) {
        this.d = i;
    }

    public final void setLogoTextSize(int i) {
        this.f = i;
        getLogoText().setTextSize((float) i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AILogoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14753a = getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_logon_margin);
        this.b = LazyKt.lazy(new c(this, context));
        this.c = LazyKt.lazy(new b(this));
        this.d = 8388691;
        this.e = 1.0f;
        this.f = getResources().getDimensionPixelSize(R$dimen.photo_editor_logo_text_size_vertical);
        LayoutInflater.from(context).inflate(R$layout.ai_logo_view_layout, (ViewGroup) this, true);
    }
}
