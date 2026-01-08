package com.oplus.gallery.pictureeditorpage.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.photoeditor.R$color;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class VideoFrameFlashRoundView extends View {

    /* renamed from: a  reason: collision with root package name */
    public float f15336a;
    public RectF b;
    public RectF c;
    public Paint d;
    public int e;

    public VideoFrameFlashRoundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15336a = (float) ogj.b(context);
        this.e = context.getResources().getDimensionPixelSize(R$dimen.picture3d_video_frame_flash_bg_width);
        Intrinsics.checkNotNullParameter(context, "context");
        Point point = new Point();
        Display display = context.getDisplay();
        if (display != null) {
            display.getRealSize(point);
        }
        this.b = new RectF(0.0f, 0.0f, (float) point.x, (float) point.y);
        int i = this.e;
        float f = (float) i;
        this.c = new RectF(f, f, (float) (point.x - i), (float) (point.y - i));
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setDither(true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 2));
        this.d.setColor(-1);
        RectF rectF = this.b;
        if (rectF != null) {
            canvas.drawRect(rectF, this.d);
            this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
            this.d.setColor(getResources().getColor(R$color.picture3d_video_frame_float_flash_color, null));
            this.d.setAlpha(52);
            RectF rectF2 = this.c;
            float f = this.f15336a;
            canvas.drawRoundRect(rectF2, f, f, this.d);
            this.d.setXfermode(null);
        }
    }
}
