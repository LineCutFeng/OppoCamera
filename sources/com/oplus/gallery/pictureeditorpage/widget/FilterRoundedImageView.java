package com.oplus.gallery.pictureeditorpage.widget;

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
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$styleable;

/* loaded from: classes10.dex */
public class FilterRoundedImageView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f15333a;
    public final RoundRectShape b;
    public BitmapShader c;
    public final int d;
    public final int e;
    public final int f;

    public FilterRoundedImageView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int saveCount = canvas.getSaveCount();
        canvas.save();
        int i2 = 0;
        int i3 = this.e;
        if (i3 > 0) {
            i = (getWidth() - i3) / 2;
        } else {
            i = 0;
        }
        int i4 = this.f;
        if (i4 > 0) {
            i2 = (getHeight() - i4) / 2;
        }
        RectF rectF = new RectF((float) i, (float) i2, (float) (getWidth() - i), (float) (getHeight() - i2));
        BitmapShader bitmapShader = this.c;
        Paint paint = this.f15333a;
        if (bitmapShader != null) {
            paint.setShader(bitmapShader);
        }
        int i5 = this.d;
        canvas.drawRoundRect(rectF, (float) i5, (float) i5, paint);
        canvas.restoreToCount(saveCount);
        paint.setShader(null);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RoundRectShape roundRectShape = this.b;
        if (roundRectShape != null) {
            roundRectShape.resize((float) getWidth(), (float) getHeight());
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            this.c = null;
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.c = new BitmapShader(bitmap, tileMode, tileMode);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Matrix matrix = new Matrix();
        matrix.setScale(((float) layoutParams.width) / ((float) bitmap.getWidth()), ((float) layoutParams.height) / ((float) bitmap.getHeight()));
        this.c.setLocalMatrix(matrix);
        postInvalidate();
    }

    public FilterRoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FilterRoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        Paint paint = new Paint();
        this.f15333a = paint;
        this.c = null;
        this.d = 0;
        this.e = -1;
        this.f = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.picture_FilterRoundedImageView);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture_FilterRoundedImageView_picture_outCornerRadius, 0);
        this.d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture_FilterRoundedImageView_picture_imageCornerRadius, 0);
        this.e = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture_FilterRoundedImageView_picture_imageWidth, -1);
        this.f = obtainStyledAttributes.getDimensionPixelSize(R$styleable.picture_FilterRoundedImageView_picture_imageHeight, -1);
        obtainStyledAttributes.recycle();
        paint.setColor(context.getColor(R$color.picture3d_filter_menu_item_void_background_color));
        paint.setFilterBitmap(true);
        paint.setAntiAlias(true);
        float f = (float) dimensionPixelSize;
        this.b = new RoundRectShape(new float[]{0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f}, null, null);
    }
}
