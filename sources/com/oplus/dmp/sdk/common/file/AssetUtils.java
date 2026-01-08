package com.oplus.dmp.sdk.common.file;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.wdo;
import com.oplus.dmp.sdk.common.Const;
import com.oplus.dmp.sdk.common.log.Logger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/* loaded from: classes5.dex */
public class AssetUtils {
    private static final int READ_BUFFER_SIZE = 2048;
    private static final String TAG = Const.getLogTag("AssetUtils");

    public static String read(Context context, String str, String str2) {
        if (context == null) {
            Logger.w(TAG, "read asset fail: context is null", new Object[0]);
            return "";
        } else if (TextUtils.isEmpty(str2)) {
            Logger.w(TAG, "read asset fail: empty file name", new Object[0]);
            return "";
        } else if (TextUtils.isEmpty(str)) {
            return read(context, str2);
        } else {
            StringBuilder a2 = wdo.a(str);
            a2.append(File.separator);
            a2.append(str2);
            return read(context, a2.toString());
        }
    }

    public static String read(@NonNull Context context, @NonNull String str) {
        try {
            InputStream open = context.getAssets().open(str);
            InputStreamReader inputStreamReader = new InputStreamReader(open, StandardCharsets.UTF_8);
            try {
                char[] cArr = new char[2048];
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = inputStreamReader.read(cArr, 0, 2048);
                    if (read == -1) {
                        break;
                    }
                    sb.append(cArr, 0, read);
                }
                String sb2 = sb.toString();
                inputStreamReader.close();
                if (open != null) {
                    open.close();
                }
                return sb2;
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            String str2 = TAG;
            Logger.w(str2, "read asset fail:" + e.getMessage(), new Object[0]);
            return "";
        }
    }
}
