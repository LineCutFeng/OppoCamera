package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.support.appcompat.R$attr;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NumberedCheckBoxDrawable.kt */
/* loaded from: classes8.dex */
public final class ind extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f5562a;
    public final Lazy b;
    public final float c;
    public final float d;
    public final Paint e;
    public int f;

    /* compiled from: NumberedCheckBoxDrawable.kt */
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

    public ind(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int color = context.getColor(R$color.base_timeline_sort_number_text_color);
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_sort_number_text_size);
        Paint paint = new Paint(5);
        paint.setColor(color);
        paint.setTextSize(dimension);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTypeface((Typeface) c2n.f.getValue());
        this.f5562a = paint;
        Lazy lazy = LazyKt.lazy(new a(context));
        this.b = lazy;
        this.c = context.getResources().getDimension(R$dimen.base_timeline_sort_number_radius);
        this.d = context.getResources().getDimension(R$dimen.base_timeline_sort_number_bg_width);
        Paint paint2 = new Paint(5);
        paint2.setColor(((Number) lazy.getValue()).intValue());
        paint2.setStyle(Paint.Style.FILL);
        this.e = paint2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.d / 2.0f;
        float exactCenterX = getBounds().exactCenterX();
        float exactCenterY = getBounds().exactCenterY();
        RectF rectF = new RectF(exactCenterX - f, exactCenterY - f, exactCenterX + f, f + exactCenterY);
        Paint paint = this.e;
        float f2 = this.c;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        String valueOf = String.valueOf(this.f);
        Rect rect = new Rect();
        Paint paint2 = this.f5562a;
        paint2.getTextBounds(valueOf, 0, valueOf.length(), rect);
        float f3 = exactCenterX - (((float) (rect.right - rect.left)) / 2.0f);
        int i = rect.bottom;
        canvas.drawText(valueOf, f3, ((((float) (i - rect.top)) / 2.0f) + exactCenterY) - ((float) i), paint2);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "state");
        invalidateSelf();
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f5562a.setAlpha(i);
        this.e.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f5562a.setColorFilter(colorFilter);
        this.e.setColorFilter(colorFilter);
    }
}
