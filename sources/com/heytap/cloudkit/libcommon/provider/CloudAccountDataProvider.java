package com.heytap.cloudkit.libcommon.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.id3;

/* loaded from: classes6.dex */
public class CloudAccountDataProvider extends ContentProvider {
    public static final String BUNDLE_KEY_LOGOUT_RESULT = "deleteSyncDataByLogout_result";
    public static final String METHOD_ON_LOGOUT = "deleteSyncDataByLogout";
    private static final String TAG = "CloudAccountDataProvider";

    @Override // android.content.ContentProvider
    @Nullable
    public Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        Log.w(TAG, "call ProcessId: " + Process.myPid() + ", method:" + str + ", arg:" + str2);
        if (!METHOD_ON_LOGOUT.equals(str)) {
            return null;
        }
        boolean parseBoolean = Boolean.parseBoolean(str2);
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(BUNDLE_KEY_LOGOUT_RESULT, id3.a.f5451a.b(parseBoolean));
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
