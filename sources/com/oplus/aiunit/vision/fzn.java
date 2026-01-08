package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkSeriesTable.kt */
/* loaded from: classes9.dex */
public final class fzn implements rw1 {

    /* compiled from: WatermarkSeriesTable.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $newVersion;
        final /* synthetic */ int $oldVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$oldVersion = i;
            this.$newVersion = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downDatabase] oldVersion=" + this.$oldVersion + ", newVersion=" + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("WatermarkSeriesTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            kg8.b("WatermarkSeriesTable", 3, "CREATE TABLE IF NOT EXISTS watermark_master_series (_id INTEGER PRIMARY KEY AUTOINCREMENT,series_id TEXT NOT NULL UNIQUE,series_name TEXT DEFAULT NULL,version TEXT DEFAULT NULL,support_regions TEXT DEFAULT NULL,publish_time TEXT DEFAULT NULL,offline_time TEXT DEFAULT NULL,type_button_id TEXT DEFAULT NULL,guide_pop_id TEXT DEFAULT NULL,corner_icon_id TEXT DEFAULT NULL,greeting_id TEXT DEFAULT NULL,style_ids TEXT DEFAULT NULL,res_all_download INTEGER DEFAULT 0);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS watermark_master_series (_id INTEGER PRIMARY KEY AUTOINCREMENT,series_id TEXT NOT NULL UNIQUE,series_name TEXT DEFAULT NULL,version TEXT DEFAULT NULL,support_regions TEXT DEFAULT NULL,publish_time TEXT DEFAULT NULL,offline_time TEXT DEFAULT NULL,type_button_id TEXT DEFAULT NULL,guide_pop_id TEXT DEFAULT NULL,corner_icon_id TEXT DEFAULT NULL,greeting_id TEXT DEFAULT NULL,style_ids TEXT DEFAULT NULL,res_all_download INTEGER DEFAULT 0);");
        }
    }
}
