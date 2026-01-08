package com.oplus.nearx.track.internal.storage.data;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.oplus.aiunit.vision.inm;
import com.oplus.aiunit.vision.tmm;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;

/* loaded from: classes11.dex */
public class EventContentProvider extends BaseStorageProvider {
    private static final String TAG = "EventContentProvider";
    private static final UriMatcher uriMatcher = new UriMatcher(-1);
    private inm mProviderHelper;

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        try {
            uriMatcher.match(uri);
        } catch (Exception e) {
            tmm.f10424a.c(TAG, e.toString(), null, new Object[0]);
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (!(contentValues == null || contentValues.size() == 0)) {
            try {
                return this.mProviderHelper.a(uriMatcher.match(uri), uri, contentValues);
            } catch (Exception e) {
                tmm.f10424a.c(TAG, e.toString(), null, new Object[0]);
            }
        }
        return uri;
    }

    @Override // com.oplus.nearx.track.internal.storage.BaseStorageProvider, android.content.ContentProvider
    public boolean onCreate() {
        String str;
        super.onCreate();
        try {
            Context context = getContext();
            if (context != null) {
                try {
                    str = context.getApplicationContext().getPackageName();
                } catch (UnsupportedOperationException unused) {
                    str = "com.oplus.track.demo.test";
                }
                this.mProviderHelper = new inm(context);
                UriMatcher uriMatcher2 = uriMatcher;
                String str2 = str + ".EventContentProvider";
                try {
                    uriMatcher2.addURI(str2, "activity_started_count", 1);
                    uriMatcher2.addURI(str2, "record_count", 2);
                    uriMatcher2.addURI(str2, "reset_record_count_with_type", 3);
                } catch (Exception e) {
                    tmm.f10424a.c("TrackProviderHelper", e.toString(), null, new Object[0]);
                }
            }
        } catch (Exception e2) {
            tmm.f10424a.c(TAG, e2.toString(), null, new Object[0]);
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Integer valueOf;
        String str3;
        try {
            int match = uriMatcher.match(uri);
            inm inm = this.mProviderHelper;
            inm.getClass();
            if (match != 1) {
                valueOf = null;
                str3 = null;
            } else {
                try {
                    valueOf = Integer.valueOf(inm.f5568a);
                    str3 = "activity_started_count";
                } catch (Exception e) {
                    tmm.f10424a.c("TrackProviderHelper", e.toString(), null, new Object[0]);
                    return null;
                }
            }
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{str3});
            matrixCursor.addRow(new Object[]{valueOf});
            return matrixCursor;
        } catch (Exception e2) {
            tmm.f10424a.c(TAG, e2.toString(), null, new Object[0]);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
