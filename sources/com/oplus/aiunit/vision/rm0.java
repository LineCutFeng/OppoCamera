package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumTable.kt */
/* loaded from: classes9.dex */
public final class rm0 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.h(context, "pref_component", "isSyncAlbumToTable", false);
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        r8j.h(context3, "pref_component", "isSyncAlbumTabTable", false);
        Context context4 = zt4.f13129a;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        r8j.h(context4, "pref_component", "isUpgradeAlbumTabUI", true);
        Context context5 = zt4.f13129a;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context5 = null;
        }
        r8j.h(context5, "pref_component", "syncAlbumGroup", false);
        Context context6 = zt4.f13129a;
        if (context6 != null) {
            context2 = context6;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        r8j.h(context2, "pref_component", "syncShortcut", false);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE  TABLE IF NOT EXISTS album (_id INTEGER PRIMARY KEY AUTOINCREMENT,album_id INTEGER DEFAULT 0,album_path TEXT DEFAULT NULL,display_name TEXT DEFAULT NULL,bucket_ids TEXT DEFAULT NULL,bucket_paths TEXT DEFAULT NULL,item_sort_type INTEGER DEFAULT -1,total_count INTEGER DEFAULT 0,trashed_count INTEGER DEFAULT 0,flags INTEGER DEFAULT 1,ordered_position INTEGER DEFAULT -1,ordered_sub_position INTEGER DEFAULT -1,date_taken INTEGER DEFAULT -1,date_modified INTEGER DEFAULT -1,cover_info TEXT DEFAULT NULL ) ");
        }
        kg8.e("AlbumTable", nx9.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2, ", sql = CREATE  TABLE IF NOT EXISTS album (_id INTEGER PRIMARY KEY AUTOINCREMENT,album_id INTEGER DEFAULT 0,album_path TEXT DEFAULT NULL,display_name TEXT DEFAULT NULL,bucket_ids TEXT DEFAULT NULL,bucket_paths TEXT DEFAULT NULL,item_sort_type INTEGER DEFAULT -1,total_count INTEGER DEFAULT 0,trashed_count INTEGER DEFAULT 0,flags INTEGER DEFAULT 1,ordered_position INTEGER DEFAULT -1,ordered_sub_position INTEGER DEFAULT -1,date_taken INTEGER DEFAULT -1,date_modified INTEGER DEFAULT -1,cover_info TEXT DEFAULT NULL ) "), null);
    }
}
