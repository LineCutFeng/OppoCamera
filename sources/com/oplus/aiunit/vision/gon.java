package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.oplus.ocs.ipu.watermark.beans.WatermarkBitmapHold;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import com.oplus.ocs.ipu.watermark.jni.ColorSelectProcessor;
import java.util.function.Supplier;

/* compiled from: WatermarkBitmapUtils.java */
/* loaded from: classes11.dex */
public final class gon {

    /* renamed from: a  reason: collision with root package name */
    public static ColorSelectProcessor f4686a;

    /* compiled from: WatermarkBitmapUtils.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f4687a = null;
        public int b = 0;
        public int c = 0;
    }

    public static a a(Bitmap bitmap, WatermarkBitmapHold watermarkBitmapHold, WatermarkYuvInfo watermarkYuvInfo) {
        int i;
        int i2;
        a aVar = new a();
        int borderX = watermarkBitmapHold.getBorderX();
        int borderY = watermarkBitmapHold.getBorderY();
        if (watermarkYuvInfo.is10bitEnable && !watermarkYuvInfo.isFromVisual && (bitmap.getHeight() < 520 || bitmap.getWidth() < 520)) {
            int max = Math.max(bitmap.getWidth(), 520);
            int max2 = Math.max(bitmap.getHeight(), 520);
            int width = 520 - bitmap.getWidth();
            int height = 520 - bitmap.getHeight();
            if (width >= borderX) {
                i = 0;
            } else {
                i = Math.max(width, 0);
            }
            if (width < borderX) {
                borderX -= Math.max(width, 0);
            }
            if (height >= borderY) {
                i2 = height;
            } else {
                i2 = 0;
            }
            if (height < borderY) {
                borderY -= Math.max(height, 0);
            }
            Bitmap b = b(max, max2, Bitmap.Config.ARGB_8888);
            new Canvas(b).drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(i, i2, bitmap.getWidth() + i, bitmap.getHeight() + i2), new Paint());
            aVar.f4687a = b;
            aVar.b = borderX;
            aVar.c = borderY;
        }
        return aVar;
    }

    public static Bitmap b(int i, int i2, @NonNull Bitmap.Config config) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        createBitmap.setDensity(eab.f3601a.getResources().getDisplayMetrics().densityDpi);
        return createBitmap;
    }

    public static int c(int i) {
        return ((i + 3) >> 2) << 2;
    }

    @NonNull
    public static Bitmap d(int i, Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap((drawable.getIntrinsicWidth() * i) / drawable.getIntrinsicHeight(), i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        createBitmap.setDensity(eab.f3601a.getResources().getDisplayMetrics().densityDpi);
        return createBitmap;
    }

    public static Bitmap e(float f, int i) {
        Drawable drawable = eab.f3601a.getDrawable(i);
        int intrinsicWidth = (int) (((float) drawable.getIntrinsicWidth()) * f);
        int intrinsicHeight = (int) (((float) drawable.getIntrinsicHeight()) * f);
        m0c.b("WatermarkBitmapUtils", new Supplier(drawable, intrinsicWidth, intrinsicHeight) { // from class: com.oplus.aiunit.vision.fon

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Drawable f4227a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.f4227a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                StringBuilder sb = new StringBuilder("getBitmapFromVectorDrawable: , drawable.getIntrinsic size: ");
                Drawable drawable2 = this.f4227a;
                sb.append(drawable2.getIntrinsicWidth());
                sb.append("x");
                sb.append(drawable2.getIntrinsicHeight());
                sb.append(", final bitmap size: ");
                sb.append(this.b);
                sb.append("x");
                sb.append(this.c);
                return sb.toString();
            }
        });
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        createBitmap.setDensity(eab.f3601a.getResources().getDisplayMetrics().densityDpi);
        return createBitmap;
    }

    public static Bitmap f(@DrawableRes int i, int i2) {
        Drawable drawable = eab.f3601a.getDrawable(i);
        if (drawable == null) {
            return null;
        }
        return d(i2, drawable);
    }

    public static Bitmap g(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postScale(-1.0f, 1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static String h(Bitmap bitmap, int i) {
        try {
            if (f4686a == null) {
                f4686a = new ColorSelectProcessor();
            }
            return f4686a.selectColor(bitmap, i);
        } catch (Exception e) {
            m0c.c("WatermarkBitmapUtils", "load selectColor library failed" + e.getMessage());
            return "";
        }
    }
}
