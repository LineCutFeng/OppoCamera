package com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.mapauto.auth.net.a;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: FilterItemView.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR*\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR*\u0010 \u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015¨\u0006!"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterItemView;", "Landroid/view/View;", "", "value", a.b, Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getInnerCircleRadius", "()F", "setInnerCircleRadius", "(F)V", "innerCircleRadius", "b", "getOuterCircleRadius", "setOuterCircleRadius", "outerCircleRadius", "", "c", "I", "getItemBackgroundId", "()I", "setItemBackgroundId", "(I)V", "itemBackgroundId", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "getOuterRingPaint", "()Landroid/graphics/Paint;", "outerRingPaint", "f", "getIconId", "setIconId", "iconId", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"Recycle", "CustomViewStyleable"})
/* loaded from: classes10.dex */
public final class FilterItemView extends View {
    public static final int i = MathKt.roundToInt(76.5f);
    public static final PorterDuffXfermode j = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);

    /* renamed from: a  reason: collision with root package name */
    public float f14714a;
    public float b;
    public int c;
    public final Paint d;
    public final Paint e;
    public int f;
    public Drawable g;
    public float h;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterItemView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getIconId() {
        return this.f;
    }

    public final float getInnerCircleRadius() {
        return this.f14714a;
    }

    public final int getItemBackgroundId() {
        return this.c;
    }

    public final float getOuterCircleRadius() {
        return this.b;
    }

    public final Paint getOuterRingPaint() {
        return this.e;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            float right = (((float) (getRight() + getLeft())) / 2.0f) - (((float) viewGroup.getWidth()) / 2.0f);
            float f = right / getContext().getResources().getDisplayMetrics().density;
            double abs = (double) Math.abs(f);
            this.h = (float) ((7.7381275E-6d * abs * abs) + (-0.003932422d * abs) + 1.0d);
            Context context = getContext();
            double abs2 = (double) Math.abs(f);
            setTranslationX((-((float) Math.signum((double) right))) * ((float) ((5.41E-4d * abs2 * abs2) + (0.023256d * abs2) + ((double) 0.0f))) * context.getResources().getDisplayMetrics().density);
            float f2 = this.b;
            float f3 = this.h;
            float f4 = (float) ((int) (f2 * f3));
            float f5 = (float) ((int) (this.f14714a * f3));
            float width = (float) (getWidth() / 2);
            float height = (float) (getHeight() / 2);
            canvas.drawCircle(width, height, f4, this.d);
            Paint paint = this.e;
            paint.setXfermode(j);
            canvas.drawCircle(width, height, f4, paint);
            paint.setXfermode(null);
            canvas.drawCircle(width, height, f4, paint);
            this.g.setBounds((int) (width - f5), (int) (height - f5), (int) (width + f5), (int) (height + f5));
            this.g.draw(canvas);
        }
    }

    public final void setIconId(int i2) {
        if (i2 != this.f) {
            this.f = i2;
            this.g = getContext().getResources().getDrawable(this.f, null);
            invalidate();
        }
    }

    public final void setInnerCircleRadius(float f) {
        boolean z;
        if (f == this.f14714a) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.f14714a = f;
            invalidate();
        }
    }

    public final void setItemBackgroundId(int i2) {
        if (i2 != this.c) {
            this.c = i2;
            this.d.setColor(getContext().getResources().getColor(i2, null));
            invalidate();
        }
    }

    public final void setOuterCircleRadius(float f) {
        boolean z;
        if (f == this.b) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.b = f;
            invalidate();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterItemView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FilterItemView(android.content.Context r4, android.util.AttributeSet r5, int r6, int r7) {
        /*
            r3 = this;
            r0 = r7 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r5 = r1
        L_0x0006:
            r7 = r7 & 4
            r0 = 0
            if (r7 == 0) goto L_0x000c
            r6 = r0
        L_0x000c:
            java.lang.String r7 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
            r3.<init>(r4, r5, r6, r0)
            android.content.res.Resources r5 = r3.getResources()
            int r6 = com.oplus.gallery.photoeditor.R$dimen.photo_editor_ai_composition_filter_list_item_stroke_width
            float r5 = r5.getDimension(r6)
            int r6 = com.oplus.gallery.photoeditor.R$color.photo_editor_ai_composition_filter_item_unselected_color
            r3.c = r6
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r7 = 1
            r6.setAntiAlias(r7)
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r6.setStyle(r0)
            android.content.res.Resources r0 = r4.getResources()
            int r2 = r3.c
            int r0 = r0.getColor(r2, r1)
            r6.setColor(r0)
            r3.d = r6
            android.graphics.Paint r6 = new android.graphics.Paint
            r6.<init>()
            r6.setAntiAlias(r7)
            android.graphics.Paint$Style r7 = android.graphics.Paint.Style.STROKE
            r6.setStyle(r7)
            r7 = -1
            r6.setColor(r7)
            int r7 = com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterItemView.i
            r6.setAlpha(r7)
            r6.setStrokeWidth(r5)
            r3.e = r6
            int r5 = com.oplus.gallery.photoeditor.R$drawable.picture3d_ai_composition_filter_default
            r3.f = r5
            android.content.res.Resources r4 = r4.getResources()
            int r5 = r3.f
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r5, r1)
            r3.g = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.h = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterItemView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
