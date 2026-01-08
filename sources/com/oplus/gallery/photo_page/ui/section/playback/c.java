package com.oplus.gallery.photo_page.ui.section.playback;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlterPlaybackThumbProgressController.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ AlterPlaybackThumbProgressController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(AlterPlaybackThumbProgressController alterPlaybackThumbProgressController) {
        super(0);
        this.this$0 = alterPlaybackThumbProgressController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        Context context = this.this$0.c.getContext();
        Rect rect = ogj.f8043a;
        float dimension = ogj.i * context.getResources().getDimension(R$dimen.photopage_halfimmersive_playback_seekbar_indicator_border);
        float dimension2 = ogj.i * context.getResources().getDimension(R$dimen.photopage_halfimmersive_playback_seekbar_indicator_width);
        float dimension3 = ogj.i * context.getResources().getDimension(R$dimen.photopage_halfimmersive_playback_seekbar_indicator_height);
        float f = ((float) 2) * dimension;
        Bitmap createBitmap = Bitmap.createBitmap((int) (dimension2 + f), (int) (dimension3 + f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float width = ((float) createBitmap.getWidth()) / 2.0f;
        Paint paint = new Paint();
        paint.setColor(context.getColor(R$color.photopage_halfimmersive_playback_seekbar_indicator_border));
        paint.setAlpha((paint.getColor() >> 24) & 255);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawLine(width, width, width, ((float) createBitmap.getHeight()) - width, paint);
        canvas.drawRoundRect(0.0f, 0.0f, (float) createBitmap.getWidth(), (float) createBitmap.getHeight(), width, width, paint);
        Paint paint2 = new Paint();
        paint2.setColor(context.getColor(R$color.photopage_halfimmersive_playback_seekbar_indicator));
        paint2.setStyle(Paint.Style.FILL);
        float width2 = ((((float) createBitmap.getWidth()) - dimension) - dimension) / 2.0f;
        canvas.drawRoundRect(dimension, dimension, ((float) createBitmap.getWidth()) - dimension, ((float) createBitmap.getHeight()) - dimension, width2, width2, paint2);
        return createBitmap;
    }
}
