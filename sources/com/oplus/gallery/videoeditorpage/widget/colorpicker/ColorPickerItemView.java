package com.oplus.gallery.videoeditorpage.widget.colorpicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.uk4;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorPickerItemView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R.\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/colorpicker/ColorPickerItemView;", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/uk4;", "value", a.b, "Lcom/oplus/aiunit/vision/uk4;", "getItemData", "()Lcom/oplus/aiunit/vision/uk4;", "setItemData", "(Lcom/oplus/aiunit/vision/uk4;)V", "itemData", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ColorPickerItemView extends View {
    public static int h = 0;
    public static int i = -1;
    public static int j = 2;
    public static int k = 2;
    public static int l = 16;

    /* renamed from: a  reason: collision with root package name */
    public uk4 f15912a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public float e;
    public float f;
    public float g;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerItemView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final uk4 getItemData() {
        return this.f15912a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.e;
        float f2 = this.f;
        Paint paint = this.c;
        canvas.drawCircle(f, f2, ((float) l) - (paint.getStrokeWidth() / 2.0f), paint);
        uk4 uk4 = this.f15912a;
        if (uk4 != null) {
            Drawable drawable = uk4.b;
            if (drawable != null) {
                float f3 = this.e;
                float intrinsicWidth = (float) ((int) (((float) drawable.getIntrinsicWidth()) / 2.0f));
                float f4 = this.f;
                float intrinsicHeight = (float) ((int) (((float) drawable.getIntrinsicHeight()) / 2.0f));
                drawable.setBounds((int) (f3 - intrinsicWidth), (int) (f4 - intrinsicHeight), (int) (f3 + intrinsicWidth), (int) (f4 + intrinsicHeight));
                drawable.draw(canvas);
            } else {
                Paint paint2 = this.b;
                paint2.setColor(uk4.f10842a);
                canvas.drawCircle(this.e, this.f, this.g - paint.getStrokeWidth(), paint2);
            }
            if (isSelected()) {
                float f5 = this.e;
                float f6 = this.f;
                Paint paint3 = this.d;
                canvas.drawCircle(f5, f6, ((float) l) - (paint3.getStrokeWidth() / 2.0f), paint3);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.e = ((float) i2) / 2.0f;
        this.f = ((float) i3) / 2.0f;
        this.g = (((float) Math.min(i2, i3)) / 2.0f) - this.c.getStrokeWidth();
    }

    public final void setItemData(uk4 uk4) {
        this.f15912a = uk4;
        invalidate();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ColorPickerItemView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(h);
        paint2.setStrokeWidth((float) j);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(i);
        paint3.setStrokeWidth((float) k);
        this.d = paint3;
    }
}
