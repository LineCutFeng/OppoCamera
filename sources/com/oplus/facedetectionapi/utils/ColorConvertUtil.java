package com.oplus.facedetectionapi.utils;

import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.facedetectionapi.FaceDetectionLibrary;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public class ColorConvertUtil {
    public static final String TAG = "ColorConvertUtil";

    public static Bitmap byteArrayToBitmap(byte[] bArr, int i, int i2) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        createBitmap.copyPixelsFromBuffer(wrap);
        return createBitmap;
    }

    public static void convertColorSpace(byte[] bArr, CvPixelFormat cvPixelFormat, int i, int i2, byte[] bArr2, CvPixelFormat cvPixelFormat2) {
        if (bArr == null || bArr2 == null) {
            Log.e("ColorConvertUtil", "illegal parameter");
        } else {
            FaceDetectionLibrary.convertColorSpace(bArr, cvPixelFormat.getValue(), i, i2, bArr2, cvPixelFormat2.getValue());
        }
    }

    public static void cropNv21DataToARGB(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            Log.e("ColorConvertUtil", "cropNv21DataToARGB failed: nv21 or argb is null ");
        } else {
            FaceDetectionLibrary.cropNv21Data(bArr, i, i2, i3, i4, i5, i6, bArr2);
        }
    }

    public static Bitmap cropNv21ToBitmap(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        if (bArr == null || i3 < 0 || i4 < 0 || i5 < 0 || i6 < 0 || i < i3 + i5 || i2 < i4 + i6) {
            Log.e("ColorConvertUtil", "cropNv21ToBitmap failed: illegal para !");
            return null;
        }
        byte[] bArr2 = new byte[i5 * i6 * 4];
        cropNv21DataToARGB(bArr, i, i2, i3, i4, i5, i6, bArr2);
        return byteArrayToBitmap(bArr2, i5, i6);
    }

    public static void getBGRFromBitmap(Bitmap bitmap, byte[] bArr) {
        if (bitmap == null || bitmap.isRecycled() || bArr == null) {
            Log.e("ColorConvertUtil", "bitmap or bgr is null !!!");
            return;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            bitmap = bitmap.copy(config2, false);
        }
        FaceDetectionLibrary.getBGRFromBitmap(bitmap, bArr);
    }
}
