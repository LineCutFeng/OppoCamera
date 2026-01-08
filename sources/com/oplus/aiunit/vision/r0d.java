package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: MigrateUtils.java */
/* loaded from: classes9.dex */
public final class r0d {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f9226a = {"attrs.db", "ocloud_gallery.db", "download.db", "ocloud.db", "tunnel.db", "virtualset.db", "albums.db", "memories.db", "tags.db", "geo.db", "movebackup.db", "interal_recycle.db", "ocr.db", "suggestions.db"};

    /* compiled from: MigrateUtils.java */
    /* loaded from: classes9.dex */
    public enum a {
        COST_TIME,
        TOTAL_CNT,
        MIGRATE_CNT,
        INTERRUPT,
        FAILED
    }

    public static int a(Context context, String str, int i) {
        return context.getSharedPreferences("pref_migrate", 0).getInt(str, i);
    }

    public static int b(int i, Context context) {
        a aVar = a.FAILED;
        return (int) context.getSharedPreferences("pref_migrate", 0).getLong("pref_migrate_table_" + i + "_type_" + aVar, 0);
    }

    public static void c(int i, Context context) {
        StringBuilder a2 = be8.a("pref_migrate_table_", i, "_type_");
        a2.append(a.FAILED);
        String sb = a2.toString();
        SharedPreferences.Editor edit = context.getSharedPreferences("pref_migrate", 0).edit();
        edit.putLong(sb, 0);
        edit.apply();
    }

    public static long d(Context context, long j, int i, a aVar) {
        long j2 = context.getSharedPreferences("pref_migrate", 0).getLong("pref_migrate_table_" + i + "_type_" + aVar, 0) + j;
        SharedPreferences.Editor edit = context.getSharedPreferences("pref_migrate", 0).edit();
        edit.putLong("pref_migrate_table_" + i + "_type_" + aVar, j2);
        edit.apply();
        return j2;
    }

    public static int e(int i, Context context) {
        a aVar = a.FAILED;
        d(context, 1, i, aVar);
        return (int) d(context, 1, i, aVar);
    }
}
