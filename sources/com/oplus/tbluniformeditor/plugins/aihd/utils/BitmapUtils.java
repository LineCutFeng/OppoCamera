package com.oplus.tbluniformeditor.plugins.aihd.utils;

import android.graphics.Bitmap;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import java.io.ByteArrayOutputStream;

/* loaded from: classes2.dex */
public class BitmapUtils {
    private static final int PICTURE_2K = 2048;
    private static final int PICTURE_4K = 4096;
    private static final int QUALITY = 100;
    private static final int QUALITY_80 = 80;
    private static final int QUALITY_90 = 90;
    private static final String TAG = "BitmapUtils";

    @Nullable
    public static byte[] base64ToBytes(@NonNull String str) {
        if (str.isEmpty()) {
            return null;
        }
        try {
            return Base64.decode(str, 2);
        } catch (Exception e) {
            cj0.f(TAG, "[base64ToBytes] error", e);
            return null;
        }
    }

    @Nullable
    public static String bitmapToBase64(@NonNull Bitmap bitmap, @NonNull Bitmap.CompressFormat compressFormat) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(compressFormat, 100, byteArrayOutputStream);
            String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            byteArrayOutputStream.close();
            return encodeToString;
        } catch (Exception e) {
            cj0.f(TAG, "[bitmapToBase64] error", e);
            return null;
        }
    }

    @Nullable
    public static String faceBitmapToBase64(@NonNull Bitmap bitmap, @NonNull Bitmap.CompressFormat compressFormat) {
        int i;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int max = Math.max(bitmap.getWidth(), bitmap.getHeight());
            if (max >= 4096) {
                i = 80;
            } else if (max >= 2048) {
                i = 90;
            } else {
                i = 100;
            }
            bitmap.compress(compressFormat, i, byteArrayOutputStream);
            String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            byteArrayOutputStream.close();
            return encodeToString;
        } catch (Exception e) {
            cj0.f(TAG, "[bitmapToBase64] error", e);
            return null;
        }
    }
}
