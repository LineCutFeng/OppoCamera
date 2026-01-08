package com.baidu.platform.comapi.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* compiled from: BitmapUtils.java */
/* loaded from: classes.dex */
public class c {
    public static Bitmap a(Drawable drawable) {
        int i;
        int i2;
        Bitmap bitmap;
        if (drawable == null) {
            return null;
        }
        try {
            if (!drawable.getBounds().isEmpty()) {
                i = drawable.getBounds().width();
            } else {
                i = drawable.getIntrinsicWidth();
            }
            if (!drawable.getBounds().isEmpty()) {
                i2 = drawable.getBounds().height();
            } else {
                i2 = drawable.getIntrinsicHeight();
            }
            if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                if (i <= bitmap.getWidth()) {
                    i = bitmap.getWidth();
                }
                if (i2 <= bitmap.getHeight()) {
                    i2 = bitmap.getHeight();
                }
            }
            if (i <= 0) {
                i = 1;
            }
            if (i2 <= 0) {
                i2 = 1;
            }
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Exception unused) {
            return null;
        }
    }
}
