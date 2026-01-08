package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

/* compiled from: SafeBoxDBHelper.java */
/* loaded from: classes8.dex */
public final class k9j {
    public static Cursor a(String[] strArr, String str, String[] strArr2) {
        Cursor cursor = null;
        try {
            ContentResolver contentResolver = zt4.f13129a.getContentResolver();
            Uri uri = i9j.f5405a;
            ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
            if (acquireUnstableContentProviderClient != null) {
                cursor = acquireUnstableContentProviderClient.query(uri, strArr, str, strArr2, null);
            } else {
                kg8.o("SafeBoxDBHelper", "query providerClient is null", null);
            }
            if (acquireUnstableContentProviderClient != null) {
                acquireUnstableContentProviderClient.close();
            }
        } catch (Exception e) {
            kg8.o("SafeBoxDBHelper", "query fail:", e);
        }
        return cursor;
    }
}
