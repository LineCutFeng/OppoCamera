package com.heytap.cloudkit.libsync.cloudswitch.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchObserver;
import com.oplus.aiunit.vision.a51;

/* loaded from: classes6.dex */
public class CloudKitSettingCache {
    private CloudKitSettingCache() {
    }

    public static int getInt(Context context, String str, int i) {
        String a2 = a51.f.b.a(context.getContentResolver(), str);
        if (a2 == null) {
            return i;
        }
        try {
            return Integer.parseInt(a2);
        } catch (NumberFormatException e) {
            Log.e("AppSettings", "System getInt has Exception: " + e.getMessage());
            return i;
        }
    }

    public static long getLong(Context context, String str, long j) {
        String a2 = a51.f.b.a(context.getContentResolver(), str);
        if (a2 == null) {
            return j;
        }
        try {
            return Long.parseLong(a2);
        } catch (NumberFormatException e) {
            Log.e("AppSettings", "System getLong has Exception: " + e.toString());
            return j;
        }
    }

    public static String getString(Context context, String str) {
        return a51.f.b.a(context.getContentResolver(), str);
    }

    public static boolean putInt(Context context, String str, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = a51.f.f1790a;
        return a51.f.b.b(contentResolver, str, Integer.toString(i));
    }

    public static boolean putLong(Context context, String str, long j) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = a51.f.f1790a;
        return a51.f.b.b(contentResolver, str, Long.toString(j));
    }

    public static boolean putString(Context context, String str, String str2) {
        return a51.f.b.b(context.getContentResolver(), str, str2);
    }

    public static void registerSwitchObserver(Context context, String str, CloudSwitchObserver cloudSwitchObserver) {
        context.getContentResolver().registerContentObserver(Uri.withAppendedPath(a51.f.f1790a, str), false, cloudSwitchObserver);
    }

    public static void unRegisterSwitchObserver(Context context, CloudSwitchObserver cloudSwitchObserver) {
        context.getContentResolver().unregisterContentObserver(cloudSwitchObserver);
    }
}
