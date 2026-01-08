package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterStyleTable.kt */
/* loaded from: classes9.dex */
public final class eun implements rw1 {

    /* compiled from: WatermarkMasterStyleTable.kt */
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

    /* compiled from: WatermarkMasterStyleTable.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $newVersion;
        final /* synthetic */ int $oldVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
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
        kg8.c("WatermarkMasterStyleTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            kg8.b("WatermarkMasterStyleTable", 3, "CREATE TABLE IF NOT EXISTS watermark_master_style (_id INTEGER PRIMARY KEY AUTOINCREMENT,style_id TEXT NOT NULL UNIQUE,intro_title_text_id TEXT DEFAULT NULL,intro_description_text_id TEXT DEFAULT NULL,intro_description_text_id_1 TEXT DEFAULT NULL,intro_description_text_id_2 TEXT DEFAULT NULL,json_url TEXT DEFAULT NULL,json_filepath TEXT DEFAULT NULL,json_md5 TEXT DEFAULT NULL UNIQUE,can_show INTEGER DEFAULT 0,version TEXT DEFAULT NULL,belong_to_series_id TEXT DEFAULT NULL);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS watermark_master_style (_id INTEGER PRIMARY KEY AUTOINCREMENT,style_id TEXT NOT NULL UNIQUE,intro_title_text_id TEXT DEFAULT NULL,intro_description_text_id TEXT DEFAULT NULL,intro_description_text_id_1 TEXT DEFAULT NULL,intro_description_text_id_2 TEXT DEFAULT NULL,json_url TEXT DEFAULT NULL,json_filepath TEXT DEFAULT NULL,json_md5 TEXT DEFAULT NULL UNIQUE,can_show INTEGER DEFAULT 0,version TEXT DEFAULT NULL,belong_to_series_id TEXT DEFAULT NULL);");
        }
        boolean z = true;
        if (1 > i || i >= 2) {
            z = false;
        }
        if (z) {
            kg8.x("WatermarkMasterStyleTable", 3, new b(i, i2));
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL("ALTER TABLE watermark_master_style ADD COLUMN intro_description_text_id_1 TEXT DEFAULT NULL");
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL("ALTER TABLE watermark_master_style ADD COLUMN intro_description_text_id_2 TEXT DEFAULT NULL");
            }
        }
    }
}
