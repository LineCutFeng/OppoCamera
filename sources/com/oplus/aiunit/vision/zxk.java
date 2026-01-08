package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.TypedValue;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.timeline.draw.SlotOverlayDrawer;
import com.support.appcompat.R$attr;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Typography;

/* compiled from: SlotWithSortOverlayDrawer.kt */
/* loaded from: classes8.dex */
public final class zxk extends SlotOverlayDrawer {
    public final Paint P;
    public final String Q;
    public final Paint X;
    public final Paint Y;
    public final Lazy Z;
    public final Paint a0;
    public final Paint e0;
    public final float R = this.l.getDimension(R$dimen.base_timeline_imported_max_width);
    public final float S = this.l.getDimension(R$dimen.base_timeline_imported_radius);
    public final float T = this.l.getDimension(R$dimen.base_timeline_imported_left_right_padding);
    public final float U = this.l.getDimension(R$dimen.base_timeline_imported_top_bottom_padding);
    public final float V = this.l.getDimension(R$dimen.base_timeline_imported_right_margin);
    public final float W = this.l.getDimension(R$dimen.base_timeline_imported_top_margin);
    public final float b0 = this.l.getDimension(R$dimen.base_timeline_sort_number_radius);
    public final float c0 = this.l.getDimension(R$dimen.base_timeline_sort_number_bg_width);
    public final float d0 = this.l.getDimension(R$dimen.base_timeline_sort_number_bg_margin);

    /* compiled from: SlotWithSortOverlayDrawer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            TypedValue typedValue = new TypedValue();
            Context context = this.$context;
            return Integer.valueOf(context.getTheme().resolveAttribute(R$attr.couiColorContainerTheme, typedValue, true) ? typedValue.data : context.getColor(R$color.base_timeline_sort_preview_orange));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zxk(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int color = context.getColor(com.oplus.gallery.framework.abilities.draganddrop.R$color.common_drag_item_selected_mask_night);
        Paint paint = new Paint(5);
        paint.setColor(color);
        this.P = paint;
        String string = this.l.getString(R$string.model_folder_imported);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.Q = string;
        float dimension = this.l.getDimension(R$dimen.base_timeline_imported_text_size);
        int color2 = context.getColor(R$color.base_timeline_imported_text_color);
        int color3 = context.getColor(R$color.base_timeline_imported_bg_color);
        Paint paint2 = new Paint(5);
        paint2.setColor(color2);
        paint2.setTextSize(dimension);
        paint2.setTextAlign(Paint.Align.LEFT);
        paint2.setTypeface(c2n.b());
        this.X = paint2;
        Paint paint3 = new Paint(5);
        paint3.setColor(color3);
        paint3.setStyle(Paint.Style.FILL);
        this.Y = paint3;
        Lazy lazy = LazyKt.lazy(new a(context));
        this.Z = lazy;
        int color4 = context.getColor(R$color.base_timeline_sort_number_text_color);
        float dimension2 = this.l.getDimension(R$dimen.base_timeline_sort_number_text_size);
        Paint paint4 = new Paint(5);
        paint4.setColor(color4);
        paint4.setTextSize(dimension2);
        paint4.setTextAlign(Paint.Align.LEFT);
        paint4.setTypeface((Typeface) c2n.f.getValue());
        this.a0 = paint4;
        Paint paint5 = new Paint(5);
        paint5.setColor(((Number) lazy.getValue()).intValue());
        paint5.setStyle(Paint.Style.FILL);
        this.e0 = paint5;
    }

    public final void d(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = (float) 2;
        float f2 = this.T;
        float f3 = this.R - (f2 * f);
        Paint paint = this.X;
        String str = this.Q;
        if (paint.measureText(str) > f3) {
            int breakText = paint.breakText(str, true, f3, null);
            StringBuilder sb = new StringBuilder();
            String substring = str.substring(0, breakText - 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            sb.append(substring);
            sb.append(Typography.ellipsis);
            str = sb.toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        float f4 = f2 * f;
        float width = f4 + ((float) rect.width());
        float height = (float) rect.height();
        float f5 = this.U;
        float f6 = (f * f5) + height;
        boolean z = this.d;
        float f7 = this.V;
        if (!z) {
            f7 = (((float) this.b) - f7) - width;
        }
        float f8 = this.W;
        RectF rectF = new RectF(f7, f8, width + f7, f6 + f8);
        Paint paint2 = this.Y;
        float f9 = this.S;
        canvas.drawRoundRect(rectF, f9, f9, paint2);
        canvas.drawText(str, f7 + f2, ((f8 + f5) + ((float) rect.height())) - ((float) rect.bottom), paint);
    }
}
