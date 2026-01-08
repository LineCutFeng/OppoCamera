package com.oplus.dmp.sdk.analyzer;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;

/* loaded from: classes5.dex */
public class DictFileProvider extends FileProvider {
    public static final String RAM_DICT_SUFFIX = ".ramdict";
    private static final String TAG = "DictFileProvider";

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public boolean onCreate() {
        Log.i(TAG, "onCreate");
        return super.onCreate();
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public ParcelFileDescriptor openFile(@NonNull Uri uri, @NonNull String str) {
        String str2 = TAG;
        Log.d(str2, "open file:" + uri);
        return super.openFile(uri, str);
    }
}
