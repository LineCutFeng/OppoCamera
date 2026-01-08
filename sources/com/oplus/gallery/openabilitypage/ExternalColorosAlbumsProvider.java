package com.oplus.gallery.openabilitypage;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import com.oplus.aiunit.vision.izb;
import com.oplus.aiunit.vision.kg8;

@Deprecated
/* loaded from: classes9.dex */
public class ExternalColorosAlbumsProvider extends ContentProvider {
    private static final String AUTHORITY = "com.oppo.gallery3d.albumsprovider";
    private static final int LOCKED_PIC = 1;
    private static final String TAG = "ExternalColorosAlbumsProvider";
    private static final UriMatcher URI_MATCHER;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URI_MATCHER = uriMatcher;
        uriMatcher.addURI(AUTHORITY, "locked_pictures", 1);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        kg8.d(TAG, "delete, uri: " + uri + ", selection: " + str);
        int match = URI_MATCHER.match(uri);
        String callingPackage = getCallingPackage();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        if (match == 1) {
            try {
                if (izb.c(callingPackage)) {
                    return izb.a(str, strArr);
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        throw new UnsupportedOperationException("delete, uri: " + uri + ", callingPkg: " + callingPackage);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        kg8.d(TAG, "insert, uri: " + uri + ", value: " + contentValues);
        int match = URI_MATCHER.match(uri);
        String callingPackage = getCallingPackage();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        if (match == 1) {
            try {
                if (izb.c(callingPackage)) {
                    return izb.b(contentValues);
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        throw new UnsupportedOperationException("insert, uri: " + uri + ", callingPkg: " + callingPackage);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        kg8.d(TAG, "onCreate");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        kg8.d(TAG, "query, uri: " + uri + ", selection: " + str);
        int match = URI_MATCHER.match(uri);
        String callingPackage = getCallingPackage();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        if (match == 1) {
            try {
                if (izb.c(callingPackage)) {
                    return izb.d(strArr, str, strArr2, str2);
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        throw new UnsupportedOperationException("query, uri: " + uri + ", callingPkg: " + callingPackage);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        kg8.d(TAG, "update, uri: " + uri + ", selection: " + str);
        int match = URI_MATCHER.match(uri);
        String callingPackage = getCallingPackage();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        if (match == 1) {
            try {
                if (izb.c(callingPackage)) {
                    return izb.e(contentValues, str, strArr);
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        throw new UnsupportedOperationException("update, uri: " + uri + ", callingPkg: " + callingPackage);
    }
}
