package com.atlas.statistic.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class SpUtil {
    public static final String KEY_EXECUTE_CLEAR_DB_FILE_TASK = "key_execute_clear_db_file_task";

    public static boolean getBoolean(Context context, String str) {
        return getBoolean(context, str, false);
    }

    public static long getExecuteClearDbFileTaskTime(Context context) {
        return getLong(context, KEY_EXECUTE_CLEAR_DB_FILE_TASK, 0);
    }

    public static int getInt(Context context, String str) {
        return getInt(context, str, 0);
    }

    public static long getLong(Context context, String str) {
        return getLong(context, str, 0);
    }

    public static SharedPreferences getSharedPreference(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static String getString(Context context, String str) {
        return getString(context, str, "");
    }

    public static HashSet<String> getStringSet(Context context, String str, Set<String> set) {
        return (HashSet) getSharedPreference(context).getStringSet(str, set);
    }

    public static void setBoolean(Context context, String str, boolean z) {
        getSharedPreference(context).edit().putBoolean(str, z).apply();
    }

    public static void setExecuteClearDbFileTaskTime(Context context, long j) {
        setLong(context, KEY_EXECUTE_CLEAR_DB_FILE_TASK, j);
    }

    public static void setInt(Context context, String str, int i) {
        getSharedPreference(context).edit().putInt(str, i).apply();
    }

    public static void setLong(Context context, String str, long j) {
        getSharedPreference(context).edit().putLong(str, j).apply();
    }

    public static void setString(Context context, String str, String str2) {
        getSharedPreference(context).edit().putString(str, str2).apply();
    }

    public static void setStringSet(Context context, String str, Set<String> set) {
        getSharedPreference(context).edit().putStringSet(str, set).apply();
    }

    public static boolean getBoolean(Context context, String str, boolean z) {
        return getSharedPreference(context).getBoolean(str, z);
    }

    public static int getInt(Context context, String str, int i) {
        return getSharedPreference(context).getInt(str, i);
    }

    public static long getLong(Context context, String str, long j) {
        return getSharedPreference(context).getLong(str, j);
    }

    public static String getString(Context context, String str, String str2) {
        return getSharedPreference(context).getString(str, str2);
    }
}
