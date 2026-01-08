package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: CoverCachedHelper.java */
/* loaded from: classes8.dex */
public final class sw4 {
    public static Bitmap a(int i, Rect rect, Bitmap bitmap, int i2) {
        if (bitmap == null || rect == null || i <= 0 || i2 <= 0) {
            return null;
        }
        float max = ((float) Math.max(bitmap.getWidth(), bitmap.getHeight())) / ((float) Math.max(i, i2));
        Rect rect2 = new Rect((int) (((float) rect.left) * max), (int) (((float) rect.top) * max), (int) (((float) rect.right) * max), (int) (((float) rect.bottom) * max));
        if (bitmap.isRecycled()) {
            return null;
        }
        Rect b = b(rect2, bitmap.getWidth(), bitmap.getHeight());
        int i3 = b.right - b.left;
        int i4 = b.bottom - b.top;
        Rect rect3 = new Rect(0, 0, i3, i4);
        Bitmap j = w52.j(i3, i4, Bitmap.Config.ARGB_8888);
        if (j == null) {
            return j;
        }
        new Canvas(j).drawBitmap(bitmap, b, rect3, (Paint) null);
        return w52.t(j, m6m.e(m6m.d(i3)), true);
    }

    public static Rect b(Rect rect, int i, int i2) {
        Rect rect2 = new Rect();
        int width = (int) ((((float) rect.width()) * 0.8f) + ((float) rect.right));
        float height = ((float) rect.height()) * 0.8f;
        rect2.left = Math.max((int) (((float) rect.left) - (((float) rect.width()) * 0.8f)), 0);
        rect2.top = Math.max((int) (((float) rect.top) - (((float) rect.height()) * 0.8f)), 0);
        rect2.right = Math.min(width, i);
        rect2.bottom = Math.min((int) (height + ((float) rect.bottom)), i2);
        return rect2;
    }
}
