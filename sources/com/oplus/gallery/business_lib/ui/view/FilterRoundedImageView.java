package com.oplus.gallery.business_lib.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.foundation.ui.R$styleable;

/* loaded from: classes8.dex */
public class FilterRoundedImageView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f13710a;
    public final RoundRectShape b;
    public final int c;
    public BitmapShader d;
    public final int e;
    public final RectF f;

    public FilterRoundedImageView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int saveCount = canvas.getSaveCount();
        canvas.save();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        BitmapShader bitmapShader = this.d;
        Paint paint = this.f13710a;
        if (bitmapShader != null) {
            paint.setShader(bitmapShader);
        }
        int i = this.e;
        canvas.drawRoundRect(rectF, (float) i, (float) i, paint);
        canvas.restoreToCount(saveCount);
        paint.setShader(null);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RoundRectShape roundRectShape = this.b;
        if (roundRectShape != null) {
            roundRectShape.resize((float) getWidth(), (float) this.c);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            this.d = null;
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new BitmapShader(bitmap, tileMode, tileMode);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Matrix matrix = new Matrix();
        matrix.setScale(((float) layoutParams.width) / ((float) bitmap.getWidth()), ((float) layoutParams.height) / ((float) bitmap.getHeight()));
        this.d.setLocalMatrix(matrix);
        postInvalidate();
    }

    public FilterRoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FilterRoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        Paint paint = new Paint();
        this.f13710a = paint;
        this.d = null;
        this.f = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FilterRoundedImageView);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FilterRoundedImageView_allCornerRadius, 0);
        this.e = dimensionPixelSize;
        obtainStyledAttributes.recycle();
        this.c = context.getResources().getDimensionPixelOffset(R$dimen.common_filter_text_background_height);
        paint.setColor(context.getColor(R$color.common_filter_background_color));
        paint.setFilterBitmap(true);
        paint.setAntiAlias(true);
        float f = (float) dimensionPixelSize;
        this.b = new RoundRectShape(new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f}, null, null);
    }
}
