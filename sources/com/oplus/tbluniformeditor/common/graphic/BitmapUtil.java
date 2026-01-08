package com.oplus.tbluniformeditor.common.graphic;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Environment;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.st7;
import com.oplus.tblplayer.misc.MediaInfo;

/* loaded from: classes12.dex */
public final class BitmapUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final String f16201a = e93.b("BitmapUtil");

    /* loaded from: classes12.dex */
    public enum CompressQuality {
        LOSSLESS,
        HIGH_QUALITY,
        LOW_QUALITY
    }

    static {
        Environment.getExternalStorageDirectory().getPath();
        int i = st7.c;
        String str = Environment.DIRECTORY_PICTURES;
    }

    public static byte[] a(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        byte[] bArr = new byte[i * 4];
        byte[] bArr2 = new byte[i];
        byte[] bArr3 = new byte[i];
        byte[] bArr4 = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int i4 = i2 * 4;
            bArr[i4] = (byte) (i3 & 255);
            bArr[i4 + 1] = (byte) ((i3 >> 8) & 255);
            bArr[i4 + 2] = (byte) ((i3 >> 16) & 255);
            bArr[i4 + 3] = 1;
        }
        return bArr;
    }

    public static boolean b(Bitmap bitmap) {
        String str = f16201a;
        if (bitmap == null) {
            cj0.f(str, "[checkIfBitmapInvalid] bitmap is null.", null);
            return true;
        } else if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            cj0.f(str, "[checkIfBitmapInvalid] bitmap dimensions are zero.", null);
            return true;
        } else if (!bitmap.isRecycled()) {
            return false;
        } else {
            cj0.f(str, "[checkIfBitmapInvalid] bitmap is recycled.", null);
            return true;
        }
    }

    public static Bitmap c(int i, int i2, Bitmap.Config config) {
        try {
            return Bitmap.createBitmap(i, i2, config);
        } catch (OutOfMemoryError e) {
            cj0.f(f16201a, "createBitmap failed: " + e.getMessage(), null);
            return null;
        }
    }

    public static Bitmap d(int i, int i2, Bitmap.Config config) {
        Bitmap c = c(i, i2, config);
        if (c == null) {
            return c(i, i2, config);
        }
        return c;
    }

    public static Bitmap e(Bitmap bitmap, Rect rect) {
        String str = f16201a;
        if (rect == null) {
            cj0.f(str, "cropBitmap: can't crop bitmap because rectF can't be null", null);
            return null;
        } else if (bitmap == null) {
            cj0.f(str, "cropBitmap: can't crop bitmap because srcBitmap is null", null);
            return null;
        } else {
            if (rect.left < 0) {
                rect.left = 0;
            }
            if (rect.top < 0) {
                rect.top = 0;
            }
            if (rect.right > bitmap.getWidth()) {
                rect.right = bitmap.getWidth();
            }
            if (rect.bottom > bitmap.getHeight()) {
                rect.bottom = bitmap.getHeight();
            }
            try {
                return Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
            } catch (IllegalArgumentException e) {
                cj0.f(str, "cropBitmap: crop bitmap fail: " + e.getMessage(), null);
                return null;
            }
        }
    }

    public static Bitmap f(Bitmap bitmap, int i, boolean z) {
        if (bitmap == null) {
            cj0.f(f16201a, "[resizeByLongSide] fail: bitmap is null", null);
            return null;
        }
        float max = ((float) i) / ((float) Math.max(bitmap.getWidth(), bitmap.getHeight()));
        if (!z && max >= 1.0f) {
            return bitmap;
        }
        int round = Math.round(((float) bitmap.getWidth()) * max);
        int round2 = Math.round(((float) bitmap.getHeight()) * max);
        if (round == bitmap.getWidth() && round2 == bitmap.getHeight()) {
            return bitmap;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap c = c(round, round2, config);
        Canvas canvas = new Canvas(c);
        canvas.scale(max, max);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(6));
        return c;
    }

    public static Bitmap g(Bitmap bitmap, int i, boolean z) {
        Bitmap bitmap2;
        IllegalArgumentException e;
        if (bitmap == null || i == 0 || i == 360) {
            return bitmap;
        }
        int i2 = (i + 360) % 360;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        float f = ((float) width) / 2.0f;
        float f2 = ((float) height) / 2.0f;
        matrix.setRotate((float) i2, f, f2);
        try {
            if (i2 == 180) {
                bitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888, true);
            } else {
                matrix.postTranslate(f2 - f, f - f2);
                bitmap2 = Bitmap.createBitmap(height, width, Bitmap.Config.ARGB_8888, true);
            }
            try {
                ColorSpace colorSpace = bitmap.getColorSpace();
                if (colorSpace == null || colorSpace.getName().equals(MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                    bitmap2.setColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                } else {
                    bitmap2.setColorSpace(colorSpace);
                }
                new Canvas(bitmap2).drawBitmap(bitmap, matrix, new Paint());
                if (z) {
                    bitmap.recycle();
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                cj0.f(f16201a, "rotateBitmap: rotate bitmap error " + e.getMessage(), null);
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                return bitmap2;
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            bitmap2 = null;
        }
        return bitmap2;
    }

    public static void h(Bitmap bitmap, ColorSpace colorSpace, String str) {
        ColorSpace colorSpace2;
        boolean z = false;
        if (bitmap != null && colorSpace != null && !bitmap.isRecycled() && bitmap.getConfig() != Bitmap.Config.ALPHA_8 && (colorSpace2 = bitmap.getColorSpace()) != null && colorSpace2.getComponentCount() == colorSpace.getComponentCount()) {
            int i = 0;
            while (true) {
                if (i < colorSpace2.getComponentCount()) {
                    if (colorSpace2.getMinValue(i) < colorSpace.getMinValue(i) || colorSpace2.getMaxValue(i) > colorSpace.getMaxValue(i)) {
                        break;
                    }
                    i++;
                } else {
                    z = true;
                    break;
                }
            }
        }
        if (!z) {
            cj0.m(f16201a, str.concat(".trySetBitmapColorSpace: the specified newColorSpace can't be set to bitmap"), null);
        } else {
            bitmap.setColorSpace(colorSpace);
        }
    }
}
