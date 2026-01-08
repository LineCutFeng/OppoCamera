package com.oplus.coreapp.appfeature;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;

/* loaded from: classes7.dex */
public final class AppFeatureProviderUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f13283a = Uri.parse("content://com.oplus.customize.coreapp.configmanager.configprovider.AppFeatureProvider").buildUpon().appendPath("app_feature").build();

    /* loaded from: classes7.dex */
    public enum CACHE_MODE {
        CACHE_ONLY,
        CACHE_AND_DB
    }

    public static boolean a(ContentResolver contentResolver, String str, boolean z) {
        String d = d(contentResolver, str, "boolean");
        if (d == null) {
            return z;
        }
        try {
            return Boolean.parseBoolean(d);
        } catch (Exception e) {
            Log.i("AppFeatureProviderUtils", "getBoolean error:" + e.toString());
            return z;
        }
    }

    public static int b(ContentResolver contentResolver, String str, int i) {
        String d = d(contentResolver, str, "int");
        if (d == null) {
            return i;
        }
        try {
            return Integer.parseInt(d);
        } catch (Exception e) {
            Log.i("AppFeatureProviderUtils", "getInt error:" + e.toString());
            return i;
        }
    }

    public static String c(ContentResolver contentResolver, String str) {
        String d = d(contentResolver, str, "String");
        if (d != null) {
            return d;
        }
        return "";
    }

    public static String d(ContentResolver contentResolver, String str, String str2) {
        Cursor cursor;
        String[] split;
        int indexOf;
        String substring;
        String str3 = null;
        if (contentResolver != null && !TextUtils.isEmpty(str)) {
            if (a.f13284a != CACHE_MODE.CACHE_ONLY) {
                cursor = contentResolver.query(f13283a, null, "featurename=?", new String[]{str}, null);
            } else {
                cursor = null;
            }
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(cursor.getColumnIndexOrThrow("parameters"));
                    if (string != null && !string.isEmpty() && (split = string.split(Constants.DataMigration.SPLIT_TAG)) != null && split.length > 0) {
                        int length = split.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                String str4 = split[i];
                                if (str4 != null && !str4.isEmpty() && (indexOf = str4.indexOf(EventType.EventAssociationExtra.JOINT)) > 0 && (substring = str4.substring(0, indexOf)) != null && substring.equals(str2)) {
                                    str3 = str4.substring(indexOf + 1);
                                    break;
                                }
                                i++;
                            } else {
                                break;
                            }
                        }
                        if (str3 != null) {
                            break;
                        }
                    }
                } while (cursor.moveToNext());
            }
            if (cursor != null) {
                cursor.close();
            }
        }
        return str3;
    }

    public static boolean e(ContentResolver contentResolver, String str) {
        Cursor cursor;
        boolean z;
        if (a.f13284a != CACHE_MODE.CACHE_ONLY) {
            cursor = contentResolver.query(f13283a, null, "featurename=?", new String[]{str}, null);
        } else {
            cursor = null;
        }
        if (cursor == null || cursor.getCount() <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (cursor != null) {
            cursor.close();
        }
        return z;
    }
}
