package com.oplus.gallery.jni;

import android.graphics.Bitmap;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class UpScale {
    private static final float DEFAULT_SCALE_NUMBER = 2.0f;
    private static final int DEFAULT_SHARPEN = 128;
    private static final int DEFAULT_SHARPEN_MAX = 256;
    private static final int DEFAULT_SHARPEN_MIN = 0;
    private static final int DEFAULT_THREAD_NUMBER = 1;
    private static final int THREAD_NUMBER_MAX = 8;
    private static final int THREAD_NUMBER_MIN = 1;
    public static final UpScale INSTANCE = new UpScale();
    private static final ScaleMethod DEFAULT_SCALE_METHOD = ScaleMethod.BICUBIC;

    /* loaded from: classes9.dex */
    public enum ScaleMethod {
        BICUBIC(0),
        BILINEAR(1);
        
        private final int value;

        ScaleMethod(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }

        /* synthetic */ ScaleMethod(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i);
        }
    }

    static {
        System.loadLibrary("upscale");
    }

    private UpScale() {
    }

    @JvmStatic
    private static final int checkNumThreads(int i) {
        int i2 = 1;
        if (i >= 1) {
            i2 = 8;
            if (i <= 8) {
                return i;
            }
        }
        return i2;
    }

    @JvmStatic
    private static final float checkScaleNumber(float f) {
        if (f < 0.0f) {
            return 2.0f;
        }
        return f;
    }

    @JvmStatic
    private static final int checkSharpen(int i) {
        if (i < 0) {
            return 0;
        }
        if (i > 256) {
            return 256;
        }
        return i;
    }

    private final native Bitmap nativeUpScaleBitmap(Bitmap bitmap, float f, int i, int i2, int i3);

    @JvmStatic
    public static final Bitmap upScaleBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, MapBundleKey.MapObjKey.OBJ_SRC);
        return upScaleBitmap(bitmap, 2.0f, 128, DEFAULT_SCALE_METHOD, 1);
    }

    @JvmStatic
    public static final Bitmap upScaleBitmap(Bitmap bitmap, float f, int i, ScaleMethod scaleMethod, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(scaleMethod, "scaleMethod");
        return INSTANCE.nativeUpScaleBitmap(bitmap, checkScaleNumber(f), checkSharpen(i), scaleMethod.getValue(), checkNumThreads(i2));
    }
}
