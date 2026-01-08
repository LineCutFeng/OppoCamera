package com.heytap.addon.media;

import android.util.Log;
import com.heytap.addon.utils.VersionUtils;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class OplusHeifConverter {
    private static final String TAG = "OplusHeifConverter";

    public static boolean convertHeifToJpegFromStream(InputStream inputStream, int i, OutputStream outputStream) {
        if (VersionUtils.greaterOrEqualsToR()) {
            try {
                return com.oplus.media.OplusHeifConverter.convertHeifToJpegFromStream(inputStream, i, outputStream);
            } catch (Exception e) {
                Log.e(TAG, "convertHeifToJpegFromStream: " + e.toString());
            }
        }
        return false;
    }
}
