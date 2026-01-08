package com.oplus.gallery.videoeditorpage.abilities.engine.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.R$styleable;

/* loaded from: classes11.dex */
public class RoundImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public int f15623a;
    public final Context b;
    public boolean c;
    public int d;
    public RectF e;
    public final Paint f;
    public final Paint g;
    public final Matrix h;
    public BitmapShader i;
    public int j;
    public float k;
    public Bitmap l;
    public RectF m;
    public final ImageView.ScaleType n;

    public RoundImageView(Context context) {
        this(context, null);
    }

    private void setupShader(Drawable drawable) {
        Bitmap bitmap;
        Drawable drawable2 = getDrawable();
        if (drawable2 != null && drawable != null) {
            if (drawable2 == drawable) {
                drawable = drawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            } else {
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                drawable.draw(canvas);
                bitmap = createBitmap;
            }
            this.l = bitmap;
            if (bitmap != null) {
                Bitmap bitmap2 = this.l;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.i = new BitmapShader(bitmap2, tileMode, tileMode);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0084  */
    @Override // android.widget.ImageView, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r12) {
        /*
        // Method dump skipped, instructions count: 249
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.engine.ui.RoundImageView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f15623a == 0) {
            if (!(Math.min(getMeasuredHeight(), getMeasuredWidth()) == 0 || getMeasuredHeight() == getMeasuredWidth())) {
                kg8.I("RoundImageView", "onMeasure, warning! w need equals to h, mType = " + this.f15623a + ", mw = " + getMeasuredWidth() + ", mh = " + getMeasuredHeight());
            }
            int max = Math.max(getMeasuredHeight(), getMeasuredWidth());
            this.j = max;
            this.k = ((float) max) / 2.0f;
            setMeasuredDimension(max, max);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f15623a == 1) {
            this.e = new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
            this.m = new RectF(1.0f, 1.0f, (float) (getWidth() - 1), (float) (getHeight() - 1));
        }
    }

    public void setHasBorder(boolean z) {
        this.c = z;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        setupShader(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        setupShader(this.b.getDrawable(i));
    }

    public void setRoundRadius(int i) {
        this.d = i;
        invalidate();
    }

    public void setType(int i) {
        if (this.f15623a != i) {
            this.f15623a = i;
            invalidate();
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15623a = 0;
        this.b = null;
        this.c = false;
        this.d = 0;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = 0;
        this.k = 0.0f;
        this.l = null;
        this.m = null;
        this.n = ImageView.ScaleType.FIT_CENTER;
        this.h = new Matrix();
        Paint paint = new Paint();
        this.f = paint;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.b = context;
        Paint paint2 = new Paint();
        this.g = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundImageView);
        this.d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.RoundImageView_imageRadius, (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
        this.f15623a = obtainStyledAttributes.getInt(R$styleable.RoundImageView_imageShape, 0);
        this.c = obtainStyledAttributes.getBoolean(R$styleable.RoundImageView_hasBorderStroke, false);
        setupShader(getDrawable());
        obtainStyledAttributes.recycle();
        this.n = getScaleType();
    }
}
