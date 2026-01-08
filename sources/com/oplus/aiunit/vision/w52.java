package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Size;
import androidx.annotation.NonNull;
import com.oplus.tblplayer.misc.MediaInfo;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.util.Locale;
import okio.Okio;
import okio.Source;

/* compiled from: BitmapUtils.java */
/* loaded from: classes9.dex */
public final class w52 {
    public static Bitmap A(int i, Bitmap bitmap) {
        Gainmap gainmap;
        Bitmap C = C(bitmap, i, false);
        if (C != bitmap) {
            return C;
        }
        if (!h01.c() || C == null) {
            gainmap = null;
        } else {
            gainmap = C.getGainmap();
            C.setGainmap(null);
        }
        Bitmap f = f(C, null);
        if (gainmap != null && h01.c()) {
            C.setGainmap(gainmap);
        }
        return f;
    }

    public static Bitmap B(Bitmap bitmap, int i, Bitmap.Config config, boolean z) {
        IllegalArgumentException e;
        IllegalStateException e2;
        Bitmap bitmap2;
        Bitmap f;
        if (bitmap == null || i == 0 || i == 360) {
            return bitmap;
        }
        Bitmap bitmap3 = null;
        if (bitmap.isRecycled()) {
            kg8.j(3, "BitmapUtils", "[rotateBitmap] rotate bitmap error, cause src is recycled!");
            return null;
        }
        int i2 = (i + 360) % 360;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        float f2 = ((float) width) / 2.0f;
        float f3 = ((float) height) / 2.0f;
        matrix.setRotate((float) i2, f2, f3);
        try {
            if (i2 == 180) {
                bitmap2 = Bitmap.createBitmap(width, height, config, true);
            } else {
                matrix.postTranslate(f3 - f2, f2 - f3);
                bitmap2 = Bitmap.createBitmap(height, width, config, true);
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
        } catch (IllegalStateException e4) {
            e2 = e4;
        }
        try {
            if (config != Bitmap.Config.ALPHA_8) {
                ColorSpace colorSpace = bitmap.getColorSpace();
                if (colorSpace == null || colorSpace.getName().equals(MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                    bitmap2.setColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                } else {
                    bitmap2.setColorSpace(colorSpace);
                }
            } else {
                kg8.d("BitmapUtils", "[rotateBitmap] unnecessary to set colorspace because config is alpha8");
            }
            new Canvas(bitmap2).drawBitmap(bitmap, matrix, new Paint());
            if (!(!h01.c() || bitmap.getGainmap() == null || (f = f(bitmap.getGainmap().getGainmapContents(), null)) == null)) {
                bitmap2.setGainmap(a42.c(f, bitmap.getGainmap()));
            }
            if (!z) {
                return bitmap2;
            }
            bitmap.recycle();
            return bitmap2;
        } catch (IllegalArgumentException e5) {
            e = e5;
            bitmap3 = bitmap2;
            StringBuilder a2 = bl2.a("[rotateBitmap] rotate bitmap error, bitmap width:", width, ", height:", height, ", rotation:");
            a2.append(i);
            kg8.o("BitmapUtils", a2.toString(), e);
            r(bitmap3);
            return bitmap3;
        } catch (IllegalStateException e6) {
            e2 = e6;
            bitmap3 = bitmap2;
            StringBuilder a3 = bl2.a("[rotateBitmap] rotate bitmap error, bitmap width:", width, ", height:", height, ", rotation:");
            a3.append(i);
            kg8.o("BitmapUtils", a3.toString(), e2);
            r(bitmap3);
            return bitmap3;
        }
    }

    public static Bitmap C(Bitmap bitmap, int i, boolean z) {
        return B(bitmap, i, Bitmap.Config.ARGB_8888, z);
    }

    public static Bitmap D(int i, int i2, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= i && height <= i2) {
            return bitmap;
        }
        if (!bitmap.isPremultiplied()) {
            kg8.b("BitmapUtils", 3, "[scaleBitmap] src has not premultiplied()");
            bitmap.setPremultiplied(true);
        }
        float f = (float) height;
        float f2 = (float) width;
        float min = Math.min((((float) i2) * 1.0f) / f, (((float) i) * 1.0f) / f2);
        return Bitmap.createScaledBitmap(bitmap, (int) (f2 * min), (int) (min * f), true);
    }

    public static Bitmap E(Bitmap bitmap, float f, boolean z) {
        if (bitmap == null || f <= 0.0f) {
            return bitmap;
        }
        return Bitmap.createScaledBitmap(bitmap, (int) (((float) bitmap.getWidth()) * f), (int) (f * ((float) bitmap.getHeight())), z);
    }

    public static Bitmap F(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        float j = oya.j((float) bitmap.getWidth(), (float) bitmap.getHeight(), (float) i, (float) i2, 2);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i > 0 && i2 > 0 && (width > i || height > i2)) {
            kg8.F("BitmapUtils", String.format(Locale.ENGLISH, "[scaleBitmap] bitmap is too large for canvas to upload, resize from (%d, %d) to (%d, %d)", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf((int) (((float) width) * j)), Integer.valueOf((int) (((float) height) * j))));
            bitmap = E(bitmap, j, true);
        }
        StringBuilder a2 = bl2.a("scaleBitmap maxWidth = ", i, "maxHeight = ", i2, ",scaledBitmap = ");
        a2.append(bitmap);
        kg8.F("BitmapUtils", a2.toString());
        return bitmap;
    }

    public static Bitmap G(Bitmap bitmap) {
        boolean z;
        if (bitmap == null) {
            kg8.I("BitmapUtils", "strideAligned bitmap is null.");
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (!tgc.o(width) || !tgc.o(height)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            width = tgc.n(bitmap.getWidth());
            height = tgc.n(bitmap.getHeight());
        }
        if (width == bitmap.getWidth() && height == bitmap.getHeight()) {
            return bitmap;
        }
        return Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    public static Bitmap H(Bitmap bitmap, int i, boolean z, Size size) {
        IllegalArgumentException e;
        int i2;
        int i3;
        int width = size.getWidth();
        int height = size.getHeight();
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || width <= 0 || height <= 0) {
            kg8.G(3, "BitmapUtils", "[transformBitmap] invalid data.false");
            return bitmap;
        }
        Bitmap bitmap2 = null;
        if (bitmap.isRecycled()) {
            kg8.l("BitmapUtils", 3, "[transformBitmap] rotate bitmap error, cause src is recycled!", null);
            return null;
        }
        int i4 = (i + 360) % 360;
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Matrix matrix = new Matrix();
        float f = ((float) width2) / 2.0f;
        float f2 = ((float) height2) / 2.0f;
        matrix.setRotate((float) i4, f, f2);
        if (i4 != 180) {
            try {
                matrix.postTranslate(f2 - f, f - f2);
            } catch (IllegalArgumentException e2) {
                e = e2;
                StringBuilder a2 = bl2.a("[transformBitmap] rotate bitmap error, bitmap width:", width2, ", height:", height2, "width:");
                u61.b(a2, width, ",height:", height, ",mirror:");
                a2.append(z);
                a2.append(", rotation:");
                a2.append(i);
                kg8.o("BitmapUtils", a2.toString(), e);
                r(bitmap2);
                return bitmap2;
            }
        }
        if (width < height) {
            i2 = ((Integer) tgc.s(Integer.valueOf(width2), Integer.valueOf(height2))).intValue();
            i3 = ((Integer) tgc.r(Integer.valueOf(width2), Integer.valueOf(height2))).intValue();
        } else {
            i2 = ((Integer) tgc.r(Integer.valueOf(width2), Integer.valueOf(height2))).intValue();
            i3 = ((Integer) tgc.s(Integer.valueOf(width2), Integer.valueOf(height2))).intValue();
        }
        float f3 = (float) width;
        float f4 = f3 / ((float) i2);
        float f5 = (float) height;
        float f6 = f5 / ((float) i3);
        if (z) {
            matrix.postScale(-1.0f, 1.0f, f3 / 2.0f, f5 / 2.0f);
        }
        Matrix matrix2 = new Matrix();
        matrix2.preScale(f4, f6);
        matrix2.postConcat(matrix);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width2, height2, matrix2, true);
        try {
            if (bitmap.getConfig() != Bitmap.Config.ALPHA_8) {
                ColorSpace colorSpace = bitmap.getColorSpace();
                if (colorSpace == null || colorSpace.getName().equals(MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                    createBitmap.setColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                } else {
                    createBitmap.setColorSpace(colorSpace);
                }
            } else {
                kg8.e("BitmapUtils", "[transformBitmap] unnecessary to set colorspace because config is alpha8", null);
            }
            if (bitmap == createBitmap) {
                return createBitmap;
            }
            r(bitmap);
            return createBitmap;
        } catch (IllegalArgumentException e3) {
            e = e3;
            bitmap2 = createBitmap;
            StringBuilder a2 = bl2.a("[transformBitmap] rotate bitmap error, bitmap width:", width2, ", height:", height2, "width:");
            u61.b(a2, width, ",height:", height, ",mirror:");
            a2.append(z);
            a2.append(", rotation:");
            a2.append(i);
            kg8.o("BitmapUtils", a2.toString(), e);
            r(bitmap2);
            return bitmap2;
        }
    }

    public static void I(Bitmap bitmap, ColorSpace colorSpace, String str) {
        ColorSpace colorSpace2;
        boolean z = false;
        if (bitmap != null && colorSpace != null && !bitmap.isRecycled() && bitmap.getConfig() != Bitmap.Config.ALPHA_8 && (colorSpace2 = bitmap.getColorSpace()) != null) {
            if (colorSpace2.getComponentCount() == colorSpace.getComponentCount()) {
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
            } else {
                kg8.G(3, "BitmapUtils", "<isBitmapColorSpaceCompatible> not same comp, return false!");
            }
        }
        if (!z) {
            kg8.K("BitmapUtils", str.concat(".trySetBitmapColorSpace: the specified newColorSpace can't be set to bitmap"), null);
        } else {
            bitmap.setColorSpace(colorSpace);
        }
    }

    public static Bitmap a(Bitmap bitmap) {
        ColorSpace colorSpace;
        int width = bitmap.getWidth();
        double d = (double) 128;
        int exponent = Math.getExponent(d);
        int i = ((width + 127) >> exponent) << exponent;
        int height = bitmap.getHeight();
        int exponent2 = Math.getExponent(d);
        int i2 = ((height + 127) >> exponent2) << exponent2;
        kg8.e("BitmapUtils", cfi.a("[addTransparentPadding] paddingWidth = ", i, ", paddingHeight = ", i2), null);
        if (bitmap.isRecycled()) {
            colorSpace = null;
        } else {
            colorSpace = bitmap.getColorSpace();
        }
        if (colorSpace == null) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, bitmap.getConfig(), bitmap.hasAlpha(), colorSpace);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(0);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    @NonNull
    public static Rect b(int i, int i2, int i3, int i4) {
        float f = (float) i;
        float f2 = (float) i2;
        float f3 = ((float) i3) / ((float) i4);
        if (f / f2 > f3) {
            int i5 = (i - ((int) (f2 * f3))) / 2;
            return new Rect(i5, 0, i - i5, i2);
        }
        int i6 = (i2 - ((int) (f / f3))) / 2;
        return new Rect(0, i6, i, i2 - i6);
    }

    public static Bitmap c(Bitmap bitmap, int i, int i2) {
        if (!bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i3 = i + 0;
            int i4 = i2 + 0;
            if (i > 0 && i2 > 0) {
                if (width == i3 && height == i4) {
                    return bitmap;
                }
                Canvas canvas = new Canvas(bitmap);
                Rect rect = new Rect();
                RectF rectF = new RectF();
                if (i < height) {
                    rect.set(i - 1, 0, i, i2);
                    rectF.set((float) i, (float) 0, (float) width, (float) i2);
                    canvas.drawBitmap(bitmap, rect, rectF, (Paint) null);
                }
                if (i2 < height) {
                    rect.set(0, -1, i, 0);
                    float f = (float) 0;
                    rectF.set(f, f, (float) i, (float) height);
                    canvas.drawBitmap(bitmap, rect, rectF, (Paint) null);
                }
            }
        }
        return bitmap;
    }

    @Deprecated
    public static byte[] d(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        if (bitmap == null || compressFormat == null || i < 0 || i > 100) {
            return new byte[0];
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
            bitmap.compress(compressFormat, i, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception e) {
            kg8.K("BitmapUtils", "compressToBytes error", e);
            return new byte[0];
        }
    }

    public static int e(Bitmap bitmap, Bitmap.CompressFormat compressFormat, long j, int i) {
        if (bitmap == null || compressFormat == null || j < 0 || i <= 0) {
            return 100;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
        try {
            bitmap.compress(compressFormat, 100, byteArrayOutputStream);
            if (((long) byteArrayOutputStream.toByteArray().length) < j) {
                return 100;
            }
            int i2 = 5;
            int i3 = 100;
            while (i3 - i2 >= i) {
                int i4 = (i3 + i2) / 2;
                byteArrayOutputStream.reset();
                bitmap.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                if (((long) byteArrayOutputStream.toByteArray().length) > j) {
                    i3 = i4;
                } else {
                    i2 = i4;
                }
            }
            return i2;
        } catch (Exception e) {
            kg8.K("BitmapUtils", "computeBitmapQualityWithinSize error", e);
            return 100;
        } finally {
            yfa.a(byteArrayOutputStream);
        }
    }

    public static Bitmap f(Bitmap bitmap, Bitmap.Config config) {
        boolean z;
        Bitmap bitmap2 = null;
        if (bitmap == null) {
            kg8.n("BitmapUtils", "[copyBitmap] copy bitmap error, cause src is null!");
        } else if (bitmap.isRecycled()) {
            kg8.n("BitmapUtils", "[copyBitmap] copy bitmap error, cause src has bean recycled!");
        } else {
            if (config == null || bitmap.isMutable()) {
                z = true;
            } else {
                z = false;
            }
            if (config == null) {
                config = a42.f(bitmap);
            }
            bitmap2 = bitmap.copy(config, z);
            if (bitmap2 != null) {
                a42.w(bitmap, bitmap2);
            }
        }
        return bitmap2;
    }

    public static boolean g(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap2 == null || bitmap.isRecycled() || bitmap2.isRecycled() || !bitmap2.isMutable() || bitmap.getByteCount() > bitmap2.getAllocationByteCount()) {
            return false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            int width2 = bitmap2.getWidth();
            int height2 = bitmap2.getHeight();
            if (!(width == width2 && height == height2)) {
                bitmap2.reconfigure(width, height, bitmap.getConfig());
            }
            Rect rect = new Rect(0, 0, width, height);
            return h(bitmap, bitmap2, rect, rect);
        }
        return false;
    }

    public static boolean h(Bitmap bitmap, Bitmap bitmap2, Rect rect, Rect rect2) {
        Bitmap f;
        if (bitmap == null || bitmap2 == null || bitmap.isRecycled() || bitmap2.isRecycled() || !bitmap2.isMutable()) {
            return false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0 && rect.left >= 0 && rect.top >= 0 && rect.right <= width && rect.bottom <= height) {
            int width2 = bitmap2.getWidth();
            int height2 = bitmap2.getHeight();
            if (width2 > 0 && height2 > 0 && rect2.left >= 0 && rect2.top >= 0 && rect2.right <= width2 && rect2.bottom <= height2) {
                ColorSpace colorSpace = bitmap.getColorSpace();
                if (colorSpace == null || colorSpace.getName().equals(MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                    I(bitmap2, ColorSpace.get(ColorSpace.Named.SRGB), "copyBitmapTo");
                } else {
                    I(bitmap2, colorSpace, "copyBitmapTo");
                }
                bitmap2.setDensity(bitmap.getDensity());
                bitmap2.setHasAlpha(bitmap.hasAlpha());
                Paint paint = new Paint(6);
                Canvas canvas = new Canvas(bitmap2);
                canvas.drawBitmap(bitmap, rect, rect2, paint);
                canvas.setBitmap(null);
                if (!(!h01.c() || bitmap.getGainmap() == null || (f = f(bitmap.getGainmap().getGainmapContents(), null)) == null)) {
                    bitmap2.setGainmap(a42.c(f, bitmap.getGainmap()));
                }
                if (!bi8.f2380a) {
                    return true;
                }
                kg8.d("BitmapUtils", "[copyBitmapTo] success, srcRect(" + rect + "), dstRect(" + rect2 + ")");
                return true;
            }
        }
        return false;
    }

    public static Bitmap i(Bitmap bitmap, f32 f32, int i, int i2) {
        Bitmap bitmap2;
        if (f32 != null) {
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            bitmap2 = f32.a(i, i2, config);
        } else {
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            Bitmap.Config config2 = bitmap.getConfig();
            if (config2 == null) {
                config2 = Bitmap.Config.ARGB_8888;
            }
            bitmap2 = Bitmap.createBitmap(i, i2, config2);
        }
        if (bitmap.getConfig() == Bitmap.Config.ALPHA_8) {
            return bitmap2;
        }
        if (bitmap.getColorSpace() == null || bitmap.getColorSpace().getName().equals(MediaInfo.RENDERER_TYPE_UNKNOWN)) {
            bitmap.setColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        }
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace == null || colorSpace.getName().equals(MediaInfo.RENDERER_TYPE_UNKNOWN)) {
            I(bitmap2, ColorSpace.get(ColorSpace.Named.SRGB), "createBitmap");
        } else {
            I(bitmap2, colorSpace, "createBitmap");
        }
        return bitmap2;
    }

    public static Bitmap j(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            bitmap = Bitmap.createBitmap(i, i2, config);
        } catch (OutOfMemoryError unused) {
            System.gc();
            System.runFinalization();
            bitmap = null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        try {
            bitmap2 = Bitmap.createBitmap(i, i2, config);
        } catch (OutOfMemoryError unused2) {
            System.gc();
            System.runFinalization();
        }
        return bitmap2;
    }

    public static Bitmap k(int i, int i2, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap D = D(i, i2, bitmap);
        if (D == bitmap) {
            return bitmap.copy(a42.f(bitmap), true);
        }
        if (D.isMutable()) {
            return bitmap;
        }
        Bitmap copy = D.copy(a42.f(D), true);
        D.recycle();
        return copy;
    }

    public static Bitmap l(Bitmap bitmap, Rect rect) {
        if (rect == null) {
            kg8.n("BitmapUtils", "[cropBitmap] can't crop bitmap because rectF can't be null");
            return null;
        } else if (bitmap == null) {
            kg8.n("BitmapUtils", "[cropBitmap] can't crop bitmap because srcBitmap is null");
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
                kg8.o("BitmapUtils", "[cropBitmap] crop bitmap fail, bitmapWidth:" + bitmap.getWidth() + ", bitmapHeight:" + bitmap.getHeight() + ", rect:" + rect.toShortString(), e);
                return null;
            }
        }
    }

    public static Bitmap m(Drawable drawable, int i, int i2) {
        Bitmap.Config config;
        if (drawable == null || q(drawable) || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return null;
        }
        if (drawable.getOpacity() != -1) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(canvas);
        return createBitmap;
    }

    public static Bitmap n(Drawable drawable, ColorSpace colorSpace) {
        Bitmap.Config config;
        Bitmap bitmap = null;
        if (drawable == null || q(drawable)) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            if (drawable.getOpacity() != -1) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            bitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
            if (colorSpace != null) {
                bitmap.setColorSpace(colorSpace);
            }
            Canvas canvas = new Canvas(bitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
        }
        return bitmap;
    }

    @NonNull
    public static Rect o(int i, int i2, Rect rect) {
        int i3;
        if (rect != null && !rect.isEmpty()) {
            int width = rect.width();
            int height = rect.height();
            int i4 = (i * height) / width;
            if (i4 > i2) {
                i3 = (width * i2) / height;
                i4 = i2;
            } else {
                i3 = i;
            }
            int min = Math.min(Math.max(0, rect.centerX() - (i3 / 2)), i - i3);
            int min2 = Math.min(Math.max(0, rect.centerY() - (i4 / 2)), i2 - i4);
            return new Rect(min, min2, i3 + min, i4 + min2);
        } else if (i > i2) {
            int i5 = (i - i2) / 2;
            return new Rect(i5, 0, i5 + i2, i2);
        } else if (i >= i2) {
            return new Rect(0, 0, i, i2);
        } else {
            int i6 = (i2 - i) / 2;
            return new Rect(0, i6, i, i6 + i);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:6:0x0016 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0000 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:7:0x0018 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    public static byte[] p(Context context, String str) {
        Throwable th;
        Closeable closeable;
        Source source;
        Exception e;
        try {
            closeable = null;
            byte[] bArr = null;
            closeable = null;
            try {
                context = context.getAssets().open(str);
                try {
                    source = Okio.source(context);
                    try {
                        bArr = Okio.buffer(source).readByteArray();
                        context = context;
                        str = source;
                    } catch (Exception e2) {
                        e = e2;
                        kg8.o("BitmapUtils", "getFileContent, e:", e);
                        context = context;
                        str = source;
                        yfa.a(str);
                        yfa.a(context);
                        return bArr;
                    }
                } catch (Exception e3) {
                    e = e3;
                    source = null;
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(closeable);
                    yfa.a(context);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                context = null;
                source = null;
            } catch (Throwable th3) {
                th = th3;
                context = 0;
            }
            yfa.a(str);
            yfa.a(context);
            return bArr;
        } catch (Throwable th4) {
            closeable = str;
            th = th4;
        }
    }

    public static boolean q(Drawable drawable) {
        Bitmap bitmap;
        if (!(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || !bitmap.isRecycled()) {
            return false;
        }
        kg8.j(3, "BitmapUtils", "[isDrawableBitmapRecycled] bitmap has been recycled!");
        return true;
    }

    public static void r(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public static Bitmap s(Bitmap bitmap, int i, boolean z, boolean z2, Rect rect, f32 f32) {
        int i2;
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.n("BitmapUtils", "resizeAndCropCenter, bitmap is null or recycled!");
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == i && height == i && rect == null) {
            return bitmap;
        }
        Rect o = o(width, height, rect);
        int width2 = o.width();
        int height2 = o.height();
        if (!z) {
            i = Math.min(i, Math.min(width2, height2));
        }
        if (width2 > height2) {
            int i3 = (width2 * i) / height2;
            i2 = i;
            i = i3;
        } else if (width2 < height2) {
            i2 = (height2 * i) / width2;
        } else {
            i2 = i;
        }
        Bitmap i4 = i(bitmap, f32, i, i2);
        new Canvas(i4).drawBitmap(bitmap, o, new RectF(0.0f, 0.0f, (float) i, (float) i2), new Paint(6));
        if (z2) {
            r(bitmap);
        }
        return i4;
    }

    public static Bitmap t(Bitmap bitmap, int i, boolean z) {
        return s(bitmap, i, true, z, null, null);
    }

    public static Bitmap u(Bitmap bitmap, f32 f32, float f, boolean z) {
        Bitmap u;
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.n("BitmapUtils", "resizeBitmapByScale, bitmap is null or recycled!");
            return null;
        }
        int round = Math.round(((float) bitmap.getWidth()) * f);
        int round2 = Math.round(((float) bitmap.getHeight()) * f);
        if (round == bitmap.getWidth() && round2 == bitmap.getHeight()) {
            return bitmap;
        }
        if (round <= 0 || round2 <= 0) {
            kg8.j(3, "BitmapUtils", cfi.a("resizeBitmapByScale, width:", round, ",height:", round2));
            return bitmap;
        }
        Bitmap i = i(bitmap, f32, round, round2);
        new Canvas(i).drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, i.getWidth(), i.getHeight()), new Paint(6));
        if (!(!h01.c() || bitmap.getGainmap() == null || (u = u(bitmap.getGainmap().getGainmapContents(), f32, f, z)) == null)) {
            i.setGainmap(a42.c(u, bitmap.getGainmap()));
        }
        if (z) {
            r(bitmap);
        }
        return i;
    }

    public static Bitmap v(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            kg8.K("BitmapUtils", "resizeDownBySideLength, bitmap is null!", null);
            return null;
        }
        float min = Math.min(((float) i) / ((float) bitmap.getWidth()), ((float) i2) / ((float) bitmap.getHeight()));
        if (min >= 1.0f) {
            return bitmap;
        }
        return u(bitmap, null, min, true);
    }

    public static Bitmap w(Bitmap bitmap, int i, boolean z) {
        return x(bitmap, null, i, false, z);
    }

    public static Bitmap x(Bitmap bitmap, f32 f32, int i, boolean z, boolean z2) {
        if (bitmap == null) {
            kg8.K("BitmapUtils", "resizeByLongSide, bitmap is null!", null);
            return null;
        }
        float max = ((float) i) / ((float) Math.max(bitmap.getWidth(), bitmap.getHeight()));
        if (z || max < 1.0f) {
            return u(bitmap, f32, max, z2);
        }
        return bitmap;
    }

    public static Bitmap y(Bitmap bitmap, f32 f32, int i, boolean z, boolean z2) {
        if (bitmap == null) {
            kg8.K("BitmapUtils", "resizeByShortSide, bitmap is null!", null);
            return null;
        }
        float min = ((float) i) / ((float) Math.min(bitmap.getWidth(), bitmap.getHeight()));
        if (z || min < 1.0f) {
            return u(bitmap, f32, min, z2);
        }
        return bitmap;
    }

    public static Bitmap z(Bitmap bitmap) {
        if (bitmap == null) {
            kg8.K("BitmapUtils", "reviseSquare bitmap is null.", null);
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (height == width) {
            return bitmap;
        }
        if (!tgc.j((float) height, (float) width, (float) 4)) {
            return bitmap;
        }
        return Bitmap.createScaledBitmap(bitmap, Math.max(bitmap.getWidth(), bitmap.getHeight()), Math.max(bitmap.getWidth(), bitmap.getHeight()), true);
    }
}
