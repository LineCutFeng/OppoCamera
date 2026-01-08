package com.oplus.gallery.basebiz.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.r8j;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.List;

/* loaded from: classes8.dex */
public class ColorMultiProcessSpProvider extends ContentProvider {
    private static final String[] CURSOR_COLUMN = {"value"};
    public static final int NAME_INDEX = 1;
    public static final int TYPE_INDEX = 0;
    public static final String VALUE = "value";

    private static Object getValue(Context context, String str, String str2) {
        if (r8j.a(context, null, str)) {
            if (str2.equalsIgnoreCase("string")) {
                return r8j.g(context, null, str, null);
            }
            if (str2.equalsIgnoreCase("boolean")) {
                return Boolean.valueOf(r8j.b(context, null, str, false));
            }
            if (str2.equalsIgnoreCase("int")) {
                return Integer.valueOf(r8j.d(context, null, str, 0));
            }
            if (str2.equalsIgnoreCase(PluginConfig.XML_TAG_LONG)) {
                return Long.valueOf(r8j.e(context, null, str, 0));
            }
            if (str2.equalsIgnoreCase("float")) {
                return Float.valueOf(r8j.c(context, null, str, 0.0f));
            }
        }
        return null;
    }

    public static synchronized <T> void save(Context context, String str, T t) {
        synchronized (ColorMultiProcessSpProvider.class) {
            SharedPreferences.Editor edit = r8j.f(context, null).edit();
            if (t instanceof Boolean) {
                edit.putBoolean(str, ((Boolean) t).booleanValue());
            } else if (t instanceof String) {
                edit.putString(str, (String) t);
            } else if (t instanceof Integer) {
                edit.putInt(str, ((Integer) t).intValue());
            } else if (t instanceof Long) {
                edit.putLong(str, ((Long) t).longValue());
            } else if (t instanceof Float) {
                edit.putFloat(str, ((Float) t).floatValue());
            }
            edit.commit();
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(Uri uri, ContentValues contentValues) {
        String str = uri.getPathSegments().get(1);
        Object obj = contentValues.get("value");
        if (obj == null) {
            return null;
        }
        save(getContext(), str, obj);
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        List<String> pathSegments = uri.getPathSegments();
        String str3 = pathSegments.get(1);
        String valueOf = String.valueOf(getValue(getContext(), str3, pathSegments.get(0)));
        MatrixCursor matrixCursor = new MatrixCursor(CURSOR_COLUMN);
        matrixCursor.addRow(new Object[]{valueOf});
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        insert(uri, contentValues);
        return 0;
    }
}
