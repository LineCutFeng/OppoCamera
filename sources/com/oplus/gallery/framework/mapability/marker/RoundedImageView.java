package com.oplus.gallery.framework.mapability.marker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.oplus.gallery.framework.mapability.R$color;
import com.oplus.gallery.framework.mapability.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RoundedImageView.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/framework/mapability/marker/RoundedImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "", "isNormal", "", "setNormalType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RoundedImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public final Path f14257a;
    public final RectF b;
    public final Path c;
    public final RectF d;
    public final Paint e;
    public float f;
    public final float g;
    public boolean h;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedImageView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipPath(COUIShapePath.getRoundRectPath(this.f14257a, this.b, this.f));
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawPath(COUIShapePath.getRoundRectPath(this.c, this.d, this.f), this.e);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = (float) i;
        float f2 = (float) i2;
        this.b.set(0.0f, 0.0f, f, f2);
        if (this.h) {
            RectF rectF = this.d;
            float f3 = this.g;
            rectF.set(f3 / 2.0f, f3 / 2.0f, f - (f3 / 2.0f), f2 - (f3 / 2.0f));
        }
    }

    public final void setNormalType(boolean z) {
        int i;
        this.h = z;
        if (z) {
            i = getContext().getResources().getDimensionPixelSize(R$dimen.map_marker_hint_photo_round_radius);
        } else {
            i = getContext().getResources().getDimensionPixelSize(R$dimen.map_marker_small_hint_photo_round_radius);
        }
        this.f = (float) i;
        invalidate();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RoundedImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14257a = new Path();
        this.b = new RectF();
        this.c = new Path();
        this.d = new RectF();
        Paint paint = new Paint();
        this.e = paint;
        this.f = (float) context.getResources().getDimensionPixelSize(R$dimen.map_marker_hint_photo_round_radius);
        float dimensionPixelSize = (float) context.getResources().getDimensionPixelSize(R$dimen.map_marker_inner_border_stroke_width);
        this.g = dimensionPixelSize;
        this.h = true;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(context.getResources().getColor(R$color.map_marker_photo_stroke, null));
        paint.setStrokeWidth(dimensionPixelSize);
    }
}
