package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;

/* compiled from: ImageUtils.java */
/* loaded from: classes9.dex */
public final class oya {
    public static float a(int i, int i2, int i3, int i4) {
        float f = (float) i3;
        float f2 = (float) i;
        float f3 = (float) i4;
        float f4 = (float) i2;
        return Math.max(Math.min(f / f2, f3 / f4), Math.min(f / f4, f3 / f2));
    }

    public static int b(int i, int i2, int i3, int i4) {
        return c(i, i2, i3, i4, false);
    }

    public static int c(int i, int i2, int i3, int i4, boolean z) {
        float f;
        float f2 = (float) i;
        float f3 = (float) i3;
        float f4 = f2 / f3;
        float f5 = (float) i2;
        float f6 = (float) i4;
        float f7 = f5 / f6;
        if (z) {
            f = Math.min(f4, f7);
        } else {
            f = Math.max(f4, f7);
        }
        float min = Math.min(f, Math.max(f2 / f6, f5 / f3));
        if (min < 1.0f) {
            return 1;
        }
        return tgc.w((int) Math.floor((double) min));
    }

    public static float d(int i, int i2) {
        if (i > 0 && i2 > 0) {
            return ((float) Math.max(i, i2)) / ((float) Math.min(i, i2));
        }
        kg8.n("ImageUtils", "calcImageRatio, size is invalid!");
        return -1.0f;
    }

    public static float e(float f, float f2, float f3, float f4) {
        if (f == 0.0f || f2 == 0.0f || f3 == 0.0f || f4 == 0.0f) {
            return 1.0f;
        }
        if (f / f2 > f3 / f4) {
            return f3 / f;
        }
        return f4 / f2;
    }

    public static int f(BitmapFactory.Options options, int i, int i2) {
        float f;
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int max = Math.max(i2, i);
        if (i3 > max || i4 > max) {
            float f2 = (float) max;
            f = (float) Math.max(Math.ceil((double) Math.max(((float) i3) / f2, ((float) i4) / f2)), 1.0d);
        } else {
            f = 1.0f;
        }
        return (int) f;
    }

    public static Bitmap g(int i, Bitmap bitmap) {
        if (bitmap == null || i == 0) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postRotate((float) i, ((float) width) / 2.0f, ((float) height) / 2.0f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        if (createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static Bitmap h(ParcelFileDescriptor parcelFileDescriptor, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor(), null, options);
        if (options.outHeight < 0) {
            return null;
        }
        options.inSampleSize = Math.max(1, f(options, i, i2) - 1);
        options.inJustDecodeBounds = false;
        Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor(), null, options);
        if (decodeFileDescriptor == null) {
            kg8.e("ImageUtils", "getScaledBitmap, return null", null);
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeFileDescriptor, i, i2, true);
        if (decodeFileDescriptor != createScaledBitmap) {
            decodeFileDescriptor.recycle();
        }
        return createScaledBitmap;
    }

    public static double i(double d, double d2, double d3, double d4) {
        if (d == 0.0d || d2 == 0.0d || d3 == 0.0d || d4 == 0.0d) {
            return 1.0d;
        }
        if (d / d2 > d3 / d4) {
            return d3 / d;
        }
        return d4 / d2;
    }

    public static float j(float f, float f2, float f3, float f4, int i) {
        float f5;
        if (i != 1) {
            if (i != 2) {
                return 1.0f;
            }
            return e(f, f2, f3, f4);
        } else if (f == 0.0f || f2 == 0.0f || f3 == 0.0f || f4 == 0.0f) {
            return 1.0f;
        } else {
            if (f / f2 > f3 / f4) {
                f5 = f4 / f2;
            } else {
                f5 = f3 / f;
            }
            return f5;
        }
    }

    public static void k(Rect rect, float f) {
        if (f != 1.0f) {
            rect.left = (int) ((((float) rect.left) * f) + 0.5f);
            rect.top = (int) ((((float) rect.top) * f) + 0.5f);
            rect.right = (int) ((((float) rect.right) * f) + 0.5f);
            rect.bottom = (int) ((((float) rect.bottom) * f) + 0.5f);
        }
    }
}
