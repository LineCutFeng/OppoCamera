package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;

/* compiled from: AiTextClipView.java */
/* loaded from: classes11.dex */
public final class l90 implements g6a {
    public static final int g = (int) (((float) zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_filter_clip_text_size)) / zt4.f13129a.getResources().getConfiguration().fontScale);
    public static final int h = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_filter_clip_text_margin_left_and_right);
    public static final int i = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_filter_clip_text_margin_top_and_bottom);
    public static final int j = ogj.a(3);
    public static final int k = zt4.f13129a.getColor(R$color.text_in_clip_background);
    public static final int l = ogj.a(2);

    /* renamed from: a  reason: collision with root package name */
    public Paint f6664a;
    public final int b = zt4.f13129a.getColor(R$color.editor_selected_ai_text_color_timeline);
    public float c;
    public float d;
    public float e;
    public Path f;

    static {
        zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_caption_clip_vertical_line_width);
        zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_caption_clip_vertical_line_height);
        zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_caption_clip_horizontal_line_width);
        zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_caption_clip_line_horizontal_min_width);
        zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_caption_clip_line_margin_start);
        zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_caption_clip_horizontal_line_margin_top);
        zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.editor_time_line_caption_clip_vertical_line_margin_top);
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void b(ClipViewWrapper clipViewWrapper, String str, long j2, long j3) {
        clipViewWrapper.postInvalidate();
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void c(Canvas canvas, ClipViewWrapper clipViewWrapper) {
        if (this.f6664a == null) {
            Paint paint = new Paint();
            this.f6664a = paint;
            paint.setAntiAlias(true);
            this.f6664a.setTextSize((float) g);
            this.f6664a.setColor(-1);
        }
        canvas.drawColor(this.b);
        BaseCaption baseCaption = clipViewWrapper.getRelativeData().n;
        if (baseCaption != null) {
            if (this.f == null) {
                this.f = new Path();
            }
            if (Float.compare(this.c, 0.0f) == 0) {
                Paint.FontMetrics fontMetrics = this.f6664a.getFontMetrics();
                float f = fontMetrics.descent;
                float f2 = fontMetrics.ascent;
                this.c = f - f2;
                this.d = Math.abs(f2);
            }
            if (Float.compare(this.e, 0.0f) == 0 && !TextUtils.isEmpty(baseCaption.getText())) {
                this.e = this.f6664a.measureText(baseCaption.getText());
            }
            this.f6664a.setColor(k);
            this.f.reset();
            float f3 = (float) l;
            xmm.f12190a.getClass();
            int min = (int) Math.min(f3, xmm.d * f3);
            Path path = this.f;
            float f4 = (float) min;
            int i2 = h;
            float f5 = (float) (i2 << 1);
            float f6 = f5 + this.e + f4;
            float f7 = this.c;
            int i3 = i;
            float f8 = (float) (i3 << 1);
            float f9 = (float) j;
            path.addRoundRect(f4, 0.0f, f6, f8 + f7, f9, f9, Path.Direction.CW);
            Path path2 = this.f;
            float f10 = f8 + this.c;
            float f11 = f10 / 2.0f;
            path2.addRect(f4, f11, f11 + f4, f10, Path.Direction.CW);
            Path path3 = this.f;
            float f12 = this.e;
            path3.addRect(((f5 + f12) / 2.0f) + f4, 0.0f, f4 + f12 + f5, (this.c + f8) / 2.0f, Path.Direction.CW);
            canvas.drawPath(this.f, this.f6664a);
            this.f6664a.setColor(-1);
            if (!TextUtils.isEmpty(baseCaption.getText())) {
                canvas.drawText(baseCaption.getText(), (float) (i2 + min), this.d + ((float) i3), this.f6664a);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g6a
    public final void a() {
    }
}
