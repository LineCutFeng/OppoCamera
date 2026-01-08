package com.meishe.libait;

import android.graphics.Bitmap;
import android.util.Log;

/* loaded from: classes6.dex */
public class AiAdjust {
    static {
        System.loadLibrary("NvAutoTone");
    }

    public static AitInfo getAitInfoFromBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            return getAutoToneParameter(BitmapUtil.bitmap2BGRAData(bitmap), bitmap.getWidth(), bitmap.getHeight(), null, new AitInfo());
        }
        Log.e("meicam", "get ait info error: bitmap is null");
        return null;
    }

    public static AitInfo getAitInfoFromUser(AitInfo aitInfo, double d) {
        if (aitInfo != null) {
            return getUserParameters(aitInfo, new AitInfo(), d);
        }
        Log.e("meicam", "get ait info error: aitInfo is null");
        return null;
    }

    public static native AitInfo getAutoToneParameter(byte[] bArr, int i, int i2, NvsImageContentInfo nvsImageContentInfo, AitInfo aitInfo);

    public static native AitInfo getUserParameters(AitInfo aitInfo, AitInfo aitInfo2, double d);

    public static AitInfo getAitInfoFromBitmap(Bitmap bitmap, NvsImageContentInfo nvsImageContentInfo) {
        if (bitmap != null) {
            return getAutoToneParameter(BitmapUtil.bitmap2BGRAData(bitmap), bitmap.getWidth(), bitmap.getHeight(), nvsImageContentInfo, new AitInfo());
        }
        Log.e("meicam", "get ait info error: bitmap is null");
        return null;
    }
}
