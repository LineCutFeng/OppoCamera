package com.oplus.dmp.sdk.common.file;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.oplus.dmp.sdk.GlobalContext;
import com.oplus.dmp.sdk.common.Const;
import com.oplus.dmp.sdk.common.log.Logger;
import java.io.File;
import java.io.IOException;

/* loaded from: classes5.dex */
public class FileUtils {
    private static final String TAG = Const.getLogTag("FileUtils");

    public static boolean delete(@NonNull String str) {
        return delete(new File(str));
    }

    public static boolean deleteFile(@NonNull File file, @NonNull String str) {
        if (!file.exists() || str.isEmpty()) {
            return false;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            return true;
        }
        if (!file2.isFile() || !file2.delete()) {
            return false;
        }
        return true;
    }

    public static long getLocalFileSize(String str) {
        return new File(str).length();
    }

    public static long getRemoteFileSize(Uri uri) {
        long j;
        ContentResolver contentResolver = GlobalContext.getContentResolver();
        if (contentResolver != null) {
            try {
                ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                if (openFileDescriptor == null) {
                    j = 0;
                } else {
                    j = openFileDescriptor.getStatSize();
                }
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return j;
            } catch (IOException e) {
                Logger.i(TAG, "getSize exception:" + e.getMessage(), new Object[0]);
            }
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean delete(@NonNull File file) {
        File[] listFiles;
        if (!file.exists()) {
            return true;
        }
        int i = 0;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            int length = listFiles.length;
            int i2 = 0;
            while (i < length) {
                i2 |= delete(listFiles[i]) ? 1 : 0;
                i++;
            }
            i = i2;
        }
        return file.delete() | i;
    }
}
