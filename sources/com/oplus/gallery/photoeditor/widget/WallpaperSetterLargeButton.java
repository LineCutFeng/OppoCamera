package com.oplus.gallery.photoeditor.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatButton;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;

/* loaded from: classes10.dex */
public class WallpaperSetterLargeButton extends AppCompatButton {

    /* renamed from: a  reason: collision with root package name */
    public final int f15168a;
    public final int b;
    public Bitmap c;
    public final Point d;
    public final Matrix e;
    public final Matrix f;
    public boolean g;
    public Bitmap h;
    public int i;
    public int j;
    public final Paint k;
    public final PorterDuffXfermode l;
    public Bitmap m;
    public final int[] n;
    public final PointF o;
    public int p;
    public final int q;

    public WallpaperSetterLargeButton(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        kg8.d("WallpaperSetterLargeButton", "onDetachedFromWindow recycle bitmap");
        super.onDetachedFromWindow();
        Bitmap bitmap = this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.c.recycle();
        }
        Bitmap bitmap2 = this.h;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.h.recycle();
        }
        Bitmap bitmap3 = this.m;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.m.recycle();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.m;
        Paint paint = this.k;
        int[] iArr = this.n;
        if (bitmap == null) {
            this.i = getHeight();
            int width = getWidth();
            this.j = width;
            this.m = Bitmap.createBitmap(width, this.i, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(this.m);
            paint.setColor(-65536);
            paint.setAntiAlias(true);
            float f = (float) this.j;
            float f2 = (float) this.i;
            float f3 = (float) this.q;
            canvas2.drawRoundRect(0.0f, 0.0f, f, f2, f3, f3, paint);
            getLocationOnScreen(iArr);
        }
        int saveLayer = canvas.saveLayer(new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight()), null);
        Bitmap bitmap2 = this.c;
        if (bitmap2 != null) {
            float width2 = (((float) this.d.x) * 1.0f) / ((float) bitmap2.getWidth());
            Matrix matrix = this.e;
            matrix.reset();
            matrix.setScale(width2, width2);
            float f4 = (float) 0;
            matrix.postTranslate(f4, f4);
            matrix.postScale(0.0f, 0.0f, f4, f4);
            matrix.postTranslate((float) (-iArr[0]), (float) (-iArr[1]));
            canvas.drawBitmap(this.c, matrix, paint);
            matrix.postTranslate((float) iArr[0], (float) iArr[1]);
        }
        if (!this.g && this.h != null) {
            canvas.translate((float) (-iArr[0]), (float) (-iArr[1]));
            canvas.drawBitmap(this.h, this.f, paint);
            canvas.translate((float) iArr[0], (float) iArr[1]);
        }
        canvas.drawColor(this.p);
        paint.setXfermode(this.l);
        canvas.drawBitmap(this.m, 0.0f, 0.0f, paint);
        paint.setXfermode(null);
        canvas.restoreToCount(saveLayer);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int left = getLeft();
        int top = getTop();
        int right = getRight();
        this.i = getBottom() - top;
        this.j = right - left;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.p = this.b;
            invalidate();
        } else if (action == 1 || action == 3) {
            this.p = this.f15168a;
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setHideMidLayer(boolean z) {
        this.g = z;
        postInvalidate();
    }

    public void setInnermostLayer(Bitmap bitmap) {
        this.c = bitmap;
        postInvalidate();
    }

    public void setMidLayer(Bitmap bitmap) {
        this.h = bitmap;
        Matrix matrix = this.f;
        PointF pointF = this.o;
        matrix.setScale(pointF.x / ((float) bitmap.getWidth()), pointF.y / ((float) this.h.getHeight()));
        postInvalidate();
    }

    public WallpaperSetterLargeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WallpaperSetterLargeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new Point();
        this.e = new Matrix();
        this.f = new Matrix();
        this.g = true;
        this.k = new Paint();
        this.l = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.n = new int[2];
        this.o = new PointF();
        this.q = 0;
        int attrColor = COUIContextUtil.getAttrColor(context, R$attr.gColorPrimary, R$color.picture_set_wallpaper_normal_color);
        this.f15168a = attrColor;
        this.b = COUIContextUtil.getAttrColor(context, com.support.appcompat.R$attr.couiColorPressBackground, R$color.picture_set_wallpaper_pressed_color);
        this.p = attrColor;
        this.q = context.getResources().getDimensionPixelOffset(R$dimen.picture_wallpaper_large_btn_background_radius);
    }
}
