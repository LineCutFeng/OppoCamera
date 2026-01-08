package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.File;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleUpgrade.kt */
/* loaded from: classes10.dex */
public final class jmi {

    /* compiled from: RecycleUpgrade.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getNeedUpgradeRecycleDataCursor " + this.$it;
        }
    }

    public static ArrayList a(Context context, Cursor cursor) {
        if (cursor.getCount() > 0) {
            c(2);
            context.getContentResolver().notifyChange(q0d.a(), null);
            ArrayList arrayList = new ArrayList();
            int columnIndex = cursor.getColumnIndex("_data");
            if (columnIndex == -1) {
                columnIndex = cursor.getColumnIndex("original_file_path");
            }
            while (cursor.moveToNext()) {
                ContentValues a2 = ali.a(cursor);
                String str = pv7.v(cursor.getString(columnIndex)).f8703a;
                String m = com.oplus.gallery.standard_lib.file.utils.a.m(str);
                String z = com.oplus.gallery.standard_lib.file.utils.a.z(str);
                a2.put("_data", str);
                a2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, m);
                a2.put("title", z);
                arrayList.add(a2);
            }
            kg8.c("RecycleUpgrade", 3, new gmi(arrayList));
            return arrayList;
        }
        c(3);
        return null;
    }

    public static Cursor b() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        File databasePath = context.getDatabasePath("recyclebin.db");
        if (databasePath != null && databasePath.exists()) {
            try {
                Result.Companion companion = Result.Companion;
                return SQLiteDatabase.openDatabase(databasePath.getPath(), null, 1).query("recyclebin", null, null, null, null, null, null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    kg8.c("RecycleUpgrade", 3, new a(c));
                }
            }
        }
        return null;
    }

    public static void c(int i) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        SharedPreferences.Editor edit = zn4.d(context).edit();
        edit.putInt("key_is_upgrade_status", i);
        edit.apply();
    }
}
