package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;

/* compiled from: EffectClipView.java */
/* loaded from: classes11.dex */
public final class yx6 implements g6a {
    public static final int g = (int) (((float) zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_filter_clip_text_size)) / zt4.f13129a.getResources().getConfiguration().fontScale);
    public static final int h = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_filter_clip_text_margin_left_and_right);
    public static final int i = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_filter_clip_text_margin_top_and_bottom);
    public static final int j = ogj.a(3);
    public static final int k = zt4.f13129a.getColor(R$color.text_in_clip_background);
    public static final int l = ogj.a(2);

    /* renamed from: a  reason: collision with root package name */
    public Paint f12757a;
    public final int b = zt4.f13129a.getColor(R$color.fx_item_background_normal);
    public float c;
    public float d;
    public float e;
    public Path f;

    @Override // com.oplus.aiunit.vision.g6a
    public final void c(Canvas canvas, ClipViewWrapper clipViewWrapper) {
        canvas.drawColor(this.b);
        if (this.f12757a == null) {
            Paint paint = new Paint();
            this.f12757a = paint;
            paint.setAntiAlias(true);
            this.f12757a.setTextSize((float) g);
            this.f12757a.setColor(-1);
        }
        String str = clipViewWrapper.getRelativeData().l;
        if (str != null) {
            if (this.f == null) {
                this.f = new Path();
            }
            if (Float.compare(this.d, 0.0f) == 0) {
                Paint.FontMetrics fontMetrics = this.f12757a.getFontMetrics();
                float f = fontMetrics.descent;
                float f2 = fontMetrics.ascent;
                this.d = f - f2;
                this.c = Math.abs(f2);
            }
            if (Float.compare(this.e, 0.0f) == 0) {
                this.e = this.f12757a.measureText(str);
            }
            this.f12757a.setColor(k);
            this.f.reset();
            float f3 = (float) l;
            xmm.f12190a.getClass();
            int min = (int) Math.min(f3, xmm.d * f3);
            Path path = this.f;
            float f4 = (float) min;
            int i2 = h;
            float f5 = (float) (i2 << 1);
            float f6 = f5 + this.e + f4;
            float f7 = this.d;
            int i3 = i;
            float f8 = (float) (i3 << 1);
            float f9 = (float) j;
            path.addRoundRect(f4, 0.0f, f6, f8 + f7, f9, f9, Path.Direction.CW);
            Path path2 = this.f;
            float f10 = f8 + this.d;
            float f11 = f10 / 2.0f;
            path2.addRect(f4, f11, f11 + f4, f10, Path.Direction.CW);
            Path path3 = this.f;
            float f12 = this.e;
            path3.addRect(((f5 + f12) / 2.0f) + f4, 0.0f, f4 + f12 + f5, (this.d + f8) / 2.0f, Path.Direction.CW);
            canvas.drawPath(this.f, this.f12757a);
            this.f12757a.setColor(-1);
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, (float) (i2 + min), this.c + ((float) i3), this.f12757a);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void b(ClipViewWrapper clipViewWrapper, String str, long j2, long j3) {
    }
}
