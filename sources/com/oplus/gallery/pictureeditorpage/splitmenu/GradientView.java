package com.oplus.gallery.pictureeditorpage.splitmenu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;

/* loaded from: classes10.dex */
public class GradientView extends View {

    /* renamed from: a  reason: collision with root package name */
    public int f15326a;
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;
    public Paint g;
    public RectF h;
    public Rect i;
    public RectF j;
    public LinearGradient k;
    public PorterDuffXfermode l;
    public Bitmap m;

    public GradientView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        this.g.setShader(this.k);
        float f3 = (float) width;
        this.h.set(0.0f, 0.0f, f3, (float) height);
        RectF rectF = this.h;
        float f4 = (float) this.c;
        canvas.drawRoundRect(rectF, f4, f4, this.g);
        this.g.setShader(null);
        this.i.set(0, 0, this.m.getWidth(), this.m.getHeight());
        int width2 = this.m.getWidth();
        int height2 = this.m.getHeight();
        if (ResourceUtils.e(getContext())) {
            f = this.f * f3;
        } else {
            f = ((1.0f - this.f) * f3) - ((float) width2);
        }
        int i = height / 2;
        int i2 = height2 / 2;
        float f5 = (float) (i - i2);
        if (ResourceUtils.e(getContext())) {
            f2 = (f3 * this.f) + ((float) width2);
        } else {
            f2 = f3 * (1.0f - this.f);
        }
        this.j.set(f, f5, f2, (float) (i + i2));
        this.g.setXfermode(this.l);
        canvas.drawBitmap(this.m, this.i, this.j, this.g);
        this.g.setXfermode(null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.d != measuredWidth || this.e != measuredHeight) {
            int[] iArr = new int[2];
            if (ResourceUtils.e(getContext())) {
                i3 = this.b;
            } else {
                i3 = this.f15326a;
            }
            iArr[0] = i3;
            if (ResourceUtils.e(getContext())) {
                i4 = this.f15326a;
            } else {
                i4 = this.b;
            }
            iArr[1] = i4;
            this.k = new LinearGradient(0.0f, 0.0f, (float) measuredWidth, (float) measuredHeight, iArr, (float[]) null, Shader.TileMode.CLAMP);
            this.d = measuredWidth;
            this.e = measuredHeight;
        }
    }

    @Keep
    public void setPercentage(float f) {
        if (f >= 1.0f) {
            this.f = 1.0f;
        } else {
            this.f = f;
        }
        invalidate();
    }

    public GradientView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GradientView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = getResources();
        this.f15326a = getContext().getColor(R$color.picture3d_delete_view_start_color);
        this.b = getContext().getColor(R$color.picture3d_delete_view_end_color);
        this.c = resources.getDimensionPixelSize(R$dimen.picture3d_tool_navigation_radius);
        this.g = new Paint(1);
        this.h = new RectF();
        this.i = new Rect();
        this.j = new RectF();
        this.l = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.m = BitmapFactory.decodeResource(getResources(), R$drawable.picture3d_gradient_mask).copy(Bitmap.Config.ARGB_8888, true);
        setLayerType(2, null);
    }
}
