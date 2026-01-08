package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes.dex */
public final class BitmapCompat {

    @RequiresApi(17)
    /* loaded from: classes.dex */
    public static class Api17Impl {
        private Api17Impl() {
        }

        @DoNotInline
        public static boolean hasMipMap(Bitmap bitmap) {
            return bitmap.hasMipMap();
        }

        @DoNotInline
        public static void setHasMipMap(Bitmap bitmap, boolean z) {
            bitmap.setHasMipMap(z);
        }
    }

    @RequiresApi(19)
    /* loaded from: classes.dex */
    public static class Api19Impl {
        private Api19Impl() {
        }

        @DoNotInline
        public static int getAllocationByteCount(Bitmap bitmap) {
            return bitmap.getAllocationByteCount();
        }
    }

    @RequiresApi(27)
    /* loaded from: classes.dex */
    public static class Api27Impl {
        private Api27Impl() {
        }

        @DoNotInline
        public static Bitmap copyBitmapIfHardware(Bitmap bitmap) {
            if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
                return bitmap;
            }
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            return bitmap.copy(Api31Impl.getHardwareBitmapConfig(bitmap), true);
        }

        @DoNotInline
        public static Bitmap createBitmapWithSourceColorspace(int i, int i2, Bitmap bitmap, boolean z) {
            Bitmap.Config config = bitmap.getConfig();
            ColorSpace colorSpace = bitmap.getColorSpace();
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (z && !bitmap.getColorSpace().equals(colorSpace2)) {
                config = Bitmap.Config.RGBA_F16;
                colorSpace = colorSpace2;
            } else if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                config = Api31Impl.getHardwareBitmapConfig(bitmap);
            }
            return Bitmap.createBitmap(i, i2, config, bitmap.hasAlpha(), colorSpace);
        }

        @DoNotInline
        public static boolean isAlreadyF16AndLinear(Bitmap bitmap) {
            ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (bitmap.getConfig() != Bitmap.Config.RGBA_F16 || !bitmap.getColorSpace().equals(colorSpace)) {
                return false;
            }
            return true;
        }
    }

    @RequiresApi(29)
    /* loaded from: classes.dex */
    public static class Api29Impl {
        private Api29Impl() {
        }

        @DoNotInline
        public static void setPaintBlendMode(Paint paint) {
            paint.setBlendMode(BlendMode.SRC);
        }
    }

    @RequiresApi(31)
    /* loaded from: classes.dex */
    public static class Api31Impl {
        private Api31Impl() {
        }

        @DoNotInline
        public static Bitmap.Config getHardwareBitmapConfig(Bitmap bitmap) {
            if (bitmap.getHardwareBuffer().getFormat() == 22) {
                return Bitmap.Config.RGBA_F16;
            }
            return Bitmap.Config.ARGB_8888;
        }
    }

    private BitmapCompat() {
    }

    @NonNull
    public static Bitmap createScaledBitmap(@NonNull Bitmap bitmap, int i, int i2, @Nullable Rect rect, boolean z) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        double d;
        double d2;
        int i8;
        int i9;
        Bitmap bitmap2;
        boolean z2;
        boolean z3;
        int i10;
        int i11;
        boolean z4;
        int i12;
        int i13;
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("dstW and dstH must be > 0!");
        } else if (rect == null || (!rect.isEmpty() && rect.left >= 0 && rect.right <= bitmap.getWidth() && rect.top >= 0 && rect.bottom <= bitmap.getHeight())) {
            Bitmap copyBitmapIfHardware = Api27Impl.copyBitmapIfHardware(bitmap);
            if (rect != null) {
                i3 = rect.width();
            } else {
                i3 = bitmap.getWidth();
            }
            if (rect != null) {
                i4 = rect.height();
            } else {
                i4 = bitmap.getHeight();
            }
            float f = ((float) i) / ((float) i3);
            float f2 = ((float) i2) / ((float) i4);
            if (rect != null) {
                i5 = rect.left;
            } else {
                i5 = 0;
            }
            if (rect != null) {
                i6 = rect.top;
            } else {
                i6 = 0;
            }
            if (i5 != 0 || i6 != 0 || i != bitmap.getWidth() || i2 != bitmap.getHeight()) {
                Paint paint = new Paint(1);
                paint.setFilterBitmap(true);
                Api29Impl.setPaintBlendMode(paint);
                if (i3 == i && i4 == i2) {
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, copyBitmapIfHardware.getConfig());
                    new Canvas(createBitmap).drawBitmap(copyBitmapIfHardware, (float) (-i5), (float) (-i6), paint);
                    return createBitmap;
                }
                double log = Math.log(2.0d);
                if (f > 1.0f) {
                    i7 = i5;
                    d = Math.ceil(Math.log((double) f) / log);
                } else {
                    i7 = i5;
                    d = Math.floor(Math.log((double) f) / log);
                }
                int i14 = (int) d;
                if (f2 > 1.0f) {
                    d2 = Math.ceil(Math.log((double) f2) / log);
                } else {
                    d2 = Math.floor(Math.log((double) f2) / log);
                }
                int i15 = (int) d2;
                if (!z || Api27Impl.isAlreadyF16AndLinear(bitmap)) {
                    bitmap2 = null;
                    i9 = i7;
                    i8 = 0;
                } else {
                    if (i14 > 0) {
                        i12 = sizeAtStep(i3, i, 1, i14);
                    } else {
                        i12 = i3;
                    }
                    if (i15 > 0) {
                        i13 = sizeAtStep(i4, i2, 1, i15);
                    } else {
                        i13 = i4;
                    }
                    Bitmap createBitmapWithSourceColorspace = Api27Impl.createBitmapWithSourceColorspace(i12, i13, bitmap, true);
                    new Canvas(createBitmapWithSourceColorspace).drawBitmap(copyBitmapIfHardware, (float) (-i7), (float) (-i6), paint);
                    i8 = 1;
                    i6 = 0;
                    i9 = 0;
                    bitmap2 = copyBitmapIfHardware;
                    copyBitmapIfHardware = createBitmapWithSourceColorspace;
                }
                Rect rect2 = new Rect(i9, i6, i3, i4);
                Rect rect3 = new Rect();
                int i16 = i14;
                int i17 = i15;
                while (true) {
                    if (i16 == 0 && i17 == 0) {
                        break;
                    }
                    if (i16 < 0) {
                        i16++;
                    } else if (i16 > 0) {
                        i16--;
                    }
                    if (i17 < 0) {
                        i17++;
                    } else if (i17 > 0) {
                        i17--;
                    }
                    rect3.set(0, 0, sizeAtStep(i3, i, i16, i14), sizeAtStep(i4, i2, i17, i15));
                    if (i16 == 0 && i17 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (bitmap2 != null && bitmap2.getWidth() == i && bitmap2.getHeight() == i2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (bitmap2 == null || bitmap2 == bitmap || ((z && !Api27Impl.isAlreadyF16AndLinear(bitmap2)) || (z2 && (!z3 || i8 != 0)))) {
                        if (!(bitmap2 == bitmap || bitmap2 == null)) {
                            bitmap2.recycle();
                        }
                        if (i16 > 0) {
                            i10 = i8;
                        } else {
                            i10 = i16;
                        }
                        int sizeAtStep = sizeAtStep(i3, i, i10, i14);
                        if (i17 > 0) {
                            i11 = i8;
                        } else {
                            i11 = i17;
                        }
                        int sizeAtStep2 = sizeAtStep(i4, i2, i11, i15);
                        if (!z || z2) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        copyBitmapIfHardware = Api27Impl.createBitmapWithSourceColorspace(sizeAtStep, sizeAtStep2, bitmap, z4);
                    } else {
                        copyBitmapIfHardware = bitmap2;
                    }
                    new Canvas(copyBitmapIfHardware).drawBitmap(copyBitmapIfHardware, rect2, rect3, paint);
                    rect2.set(rect3);
                    bitmap2 = copyBitmapIfHardware;
                    paint = paint;
                }
                if (!(bitmap2 == bitmap || bitmap2 == null)) {
                    bitmap2.recycle();
                }
                return copyBitmapIfHardware;
            } else if (!bitmap.isMutable() || bitmap != copyBitmapIfHardware) {
                return copyBitmapIfHardware;
            } else {
                return bitmap.copy(bitmap.getConfig(), true);
            }
        } else {
            throw new IllegalArgumentException("srcRect must be contained by srcBm!");
        }
    }

    public static int getAllocationByteCount(@NonNull Bitmap bitmap) {
        return Api19Impl.getAllocationByteCount(bitmap);
    }

    public static boolean hasMipMap(@NonNull Bitmap bitmap) {
        return Api17Impl.hasMipMap(bitmap);
    }

    public static void setHasMipMap(@NonNull Bitmap bitmap, boolean z) {
        Api17Impl.setHasMipMap(bitmap, z);
    }

    @VisibleForTesting
    public static int sizeAtStep(int i, int i2, int i3, int i4) {
        if (i3 == 0) {
            return i2;
        }
        if (i3 > 0) {
            return i * (1 << (i4 - i3));
        }
        return i2 << ((-i3) - 1);
    }
}
