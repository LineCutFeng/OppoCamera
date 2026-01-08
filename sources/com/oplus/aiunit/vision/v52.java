package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: BitmapUtils.java */
/* loaded from: classes11.dex */
public final class v52 {
    public static Bitmap a(Bitmap bitmap, int i) {
        if (bitmap == null) {
            kg8.K("BitmapUtils", "resizeAndCropCenter, bitmap is null!", null);
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == i && height == i) {
            return bitmap;
        }
        float min = ((float) i) / ((float) Math.min(width, height));
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i, config);
        int round = Math.round(((float) bitmap.getWidth()) * min);
        int round2 = Math.round(((float) bitmap.getHeight()) * min);
        Canvas canvas = new Canvas(createBitmap);
        canvas.translate(((float) (i - round)) / 2.0f, ((float) (i - round2)) / 2.0f);
        canvas.scale(min, min);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(6));
        return createBitmap;
    }
}
