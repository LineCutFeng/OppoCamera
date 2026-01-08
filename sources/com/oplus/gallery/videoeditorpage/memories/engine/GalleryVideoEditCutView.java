package com.oplus.gallery.videoeditorpage.memories.engine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;

/* loaded from: classes11.dex */
public class GalleryVideoEditCutView extends View {
    public static final int f = Color.argb(255, 255, 255, 255);
    public static final int g = Color.argb(128, 255, 255, 255);
    public static final int h = Color.argb(255, 255, 255, 255);

    /* renamed from: a  reason: collision with root package name */
    public Paint f15665a;
    public Paint b;
    public Paint c;
    public int d = 0;
    public Rect e = new Rect(0, 0, 0, 0);

    public GalleryVideoEditCutView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        this.d = getResources().getDimensionPixelSize(R$dimen.editor_cut_view_center_line_width);
        this.c = new Paint();
        this.c.setColor(getContext().getColor(R$color.videoeditor_video_editor_background_color_edit));
        Paint paint = new Paint();
        this.f15665a = paint;
        paint.setColor(f);
        new Paint().setColor(h);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setColor(g);
    }

    public Rect getSelectRect() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float f2 = (float) width;
        canvas.drawRect(0.0f, 0.0f, f2, (float) this.e.top, this.c);
        float f3 = (float) height;
        canvas.drawRect(0.0f, 0.0f, (float) this.e.left, f3, this.c);
        canvas.drawRect(0.0f, (float) this.e.bottom, f2, f3, this.c);
        canvas.drawRect((float) this.e.right, 0.0f, f2, f3, this.c);
        Rect rect = this.e;
        float f4 = (float) rect.left;
        int i = rect.top;
        canvas.drawRect(f4, (float) i, (float) rect.right, (float) (i + 4), this.f15665a);
        Rect rect2 = this.e;
        int i2 = rect2.left;
        canvas.drawRect((float) i2, (float) (rect2.top + 4), (float) (i2 + 4), (float) (rect2.bottom - 4), this.f15665a);
        Rect rect3 = this.e;
        int i3 = rect3.right;
        canvas.drawRect((float) (i3 - 4), (float) (rect3.top + 4), (float) i3, (float) (rect3.bottom - 4), this.f15665a);
        Rect rect4 = this.e;
        float f5 = (float) rect4.left;
        int i4 = rect4.bottom;
        canvas.drawRect(f5, (float) (i4 - 4), (float) rect4.right, (float) i4, this.f15665a);
        int width2 = this.e.width() / 3;
        int height2 = this.e.height() / 3;
        Rect rect5 = this.e;
        int i5 = rect5.left + width2;
        canvas.drawRect((float) i5, (float) (rect5.top + 4), (float) (i5 + this.d), (float) (rect5.bottom - 4), this.b);
        Rect rect6 = this.e;
        int i6 = (width2 * 2) + rect6.left;
        canvas.drawRect((float) i6, (float) (rect6.top + 4), (float) (i6 + this.d), (float) (rect6.bottom - 4), this.b);
        Rect rect7 = this.e;
        float f6 = (float) (rect7.left + 4);
        int i7 = rect7.top + height2;
        canvas.drawRect(f6, (float) i7, (float) (rect7.right - 4), (float) (i7 + this.d), this.b);
        Rect rect8 = this.e;
        float f7 = (float) (rect8.left + 4);
        int i8 = (height2 * 2) + rect8.top;
        canvas.drawRect(f7, (float) i8, (float) (rect8.right - 4), (float) (i8 + this.d), this.b);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setSelectRect(Rect rect) {
        this.e = rect;
        invalidate();
    }

    public GalleryVideoEditCutView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
