package com.oplus.tblplayer.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;

/* loaded from: classes8.dex */
public class FileUtil {
    private static final String TAG = "FileUtil";

    public static File getDirectoryByName(@NonNull Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        File file = null;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            try {
                file = applicationContext.getExternalFilesDir(str);
            } catch (Exception unused) {
                LogUtil.e(TAG, " get external files dir failed. ");
            }
        }
        if (file == null) {
            return applicationContext.getDir(str, 0);
        }
        return file;
    }

    public static File getDirectoryByPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (file.exists() || file.mkdir()) {
            return file;
        }
        return null;
    }
}
