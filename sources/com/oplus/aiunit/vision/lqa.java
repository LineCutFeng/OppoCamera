package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipView;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;

/* compiled from: IconClipView.java */
/* loaded from: classes11.dex */
public final class lqa implements g6a {
    public static final int o = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_label_margin_top);
    public final int b;
    public final int c;
    public final int d;
    public final int g;
    public final int h;
    public Bitmap j;
    public Paint k;
    public float l;
    public float m;
    public Path n;

    /* renamed from: a  reason: collision with root package name */
    public final int f6875a = ogj.a(4);
    public final int e = zt4.f13129a.getColor(R$color.text_in_clip_background);
    public final boolean f = ResourceUtils.e(zt4.f13129a);
    public int i = zt4.f13129a.getColor(R$color.filter_item_background_normal);

    public lqa() {
        Resources resources = zt4.f13129a.getResources();
        this.b = (int) (((float) resources.getDimensionPixelSize(R$dimen.videoeditor_time_icon_clip_text_size)) / resources.getConfiguration().fontScale);
        this.c = resources.getDimensionPixelSize(R$dimen.videoeditor_time_line_clip_text_margin_end);
        this.d = resources.getDimensionPixelSize(R$dimen.videoeditor_time_line_clip_text_margin_start);
        this.g = resources.getDimensionPixelSize(R$dimen.videoeditor_time_line_clip_text_img_space);
        this.h = resources.getDimensionPixelSize(R$dimen.videoeditor_time_line_clip_height);
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void c(Canvas canvas, ClipViewWrapper clipViewWrapper) {
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        boolean z;
        float f4;
        float f5;
        canvas.drawColor(this.i);
        if (this.k == null) {
            Paint paint = new Paint();
            this.k = paint;
            paint.setAntiAlias(true);
            this.k.setTextSize((float) this.b);
            this.k.setColor(-1);
        }
        if (this.n == null) {
            this.n = new Path();
        }
        String str = clipViewWrapper.getRelativeData().l;
        if (str != null) {
            if (Float.compare(this.m, 0.0f) == 0) {
                Paint.FontMetrics fontMetrics = this.k.getFontMetrics();
                float f6 = fontMetrics.descent;
                float f7 = fontMetrics.ascent;
                this.m = f6 - f7;
                this.l = Math.abs(f7);
            }
            float measureText = this.k.measureText(str);
            this.k.setColor(this.e);
            this.n.reset();
            Bitmap bitmap = this.j;
            int i3 = this.g;
            int i4 = this.c;
            int i5 = this.d;
            if (bitmap != null) {
                i2 = bitmap.getWidth();
                i = this.j.getHeight();
                f = ((float) (i5 + i2 + i3)) + measureText + ((float) i4);
            } else {
                f = ((float) i5) + measureText + ((float) i4);
                i2 = 0;
                i = 0;
            }
            float f8 = (float) this.h;
            boolean z2 = this.f;
            if (z2) {
                f2 = (float) canvas.getWidth();
            } else {
                f2 = 0.0f;
            }
            int i6 = this.f6875a;
            if (z2) {
                float f9 = (float) ClipView.g;
                float f10 = (float) i6;
                this.n.addRoundRect(f2 - f, 0.0f, f2, f8, new float[]{0.0f, 0.0f, f9, f9, 0.0f, 0.0f, f10, f10}, Path.Direction.CW);
                z = z2;
                f3 = f8;
            } else {
                float f11 = (float) ClipView.g;
                float f12 = (float) i6;
                float[] fArr = {f11, f11, 0.0f, 0.0f, f12, f12, 0.0f, 0.0f};
                z = z2;
                f3 = f8;
                this.n.addRoundRect(f2, 0.0f, f, f3, fArr, Path.Direction.CW);
            }
            canvas.drawPath(this.n, this.k);
            if (z) {
                f4 = (f2 - ((float) i5)) - ((float) i2);
                if (this.j != null) {
                    f5 = (f4 - measureText) - ((float) i3);
                } else {
                    f5 = (f2 - measureText) - ((float) i4);
                }
            } else {
                f4 = f2 + ((float) i5);
                if (this.j != null) {
                    f5 = ((float) i2) + f4 + ((float) i3);
                } else {
                    f5 = (float) i4;
                }
            }
            this.k.setColor(-1);
            Bitmap bitmap2 = this.j;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, f4, vp1.a(f3, (float) i, 2.0f, 1.0f), this.k);
            }
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, f5, this.l + ((float) o), this.k);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void b(ClipViewWrapper clipViewWrapper, String str, long j, long j2) {
    }
}
