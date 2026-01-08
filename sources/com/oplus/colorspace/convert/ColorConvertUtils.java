package com.oplus.colorspace.convert;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorConvertUtils.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H J\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H J!\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH ¨\u0006\u0010"}, d2 = {"Lcom/oplus/colorspace/convert/ColorConvertUtils;", "", "", "srcPoint", "targetPoint", "", "updateConvertMatrix", MapBundleKey.MapObjKey.OBJ_SRC, TypedValues.AttributesType.S_TARGET, "", "getConvertMatrix", "Landroid/graphics/Bitmap;", "bitmap", "convertColor", "<init>", "()V", "com.oplus.colorspace.converter_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes7.dex */
public final class ColorConvertUtils {
    static {
        new ColorConvertUtils();
        System.loadLibrary("ColorSpaceConverter");
    }

    @JvmStatic
    @RequiresApi(26)
    public static final void a(ColorSpace colorSpace, ColorSpace colorSpace2, Bitmap bitmap) {
        Intrinsics.checkParameterIsNotNull(colorSpace, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkParameterIsNotNull(colorSpace2, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        convertColor(b(colorSpace), b(colorSpace2), bitmap);
    }

    @JvmStatic
    @RequiresApi(26)
    public static final int b(ColorSpace colorSpace) {
        Intrinsics.checkParameterIsNotNull(colorSpace, "cp");
        if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.SRGB))) {
            return 0;
        }
        if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
            return 1;
        }
        if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB))) {
            return 2;
        }
        if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.DCI_P3))) {
            return 3;
        }
        if (Intrinsics.areEqual(colorSpace, ColorSpace.get(ColorSpace.Named.BT2020))) {
            return 4;
        }
        return 0;
    }

    @JvmStatic
    public static final native void convertColor(int i, int i2, Bitmap bitmap);

    @JvmStatic
    public static final native float[] getConvertMatrix(int i, int i2);

    @JvmStatic
    public static final native void updateConvertMatrix(int i, int i2);
}
