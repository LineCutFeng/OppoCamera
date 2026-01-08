package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkStyleResourceTable.kt */
/* loaded from: classes9.dex */
public final class rzn implements rw1 {

    /* compiled from: WatermarkStyleResourceTable.kt */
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
        kg8.c("WatermarkStyleResourceTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            kg8.b("WatermarkStyleResourceTable", 3, "CREATE TABLE IF NOT EXISTS watermark_style_resource (_id INTEGER PRIMARY KEY AUTOINCREMENT,res_id TEXT NOT NULL UNIQUE,res_name TEXT DEFAULT NULL,res_type TEXT DEFAULT NULL,res_url TEXT DEFAULT NULL,res_md5 TEXT DEFAULT NULL,res_filepath TEXT DEFAULT NULL,version TEXT DEFAULT NULL,belong_to_style_id TEXT DEFAULT NULL);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS watermark_style_resource (_id INTEGER PRIMARY KEY AUTOINCREMENT,res_id TEXT NOT NULL UNIQUE,res_name TEXT DEFAULT NULL,res_type TEXT DEFAULT NULL,res_url TEXT DEFAULT NULL,res_md5 TEXT DEFAULT NULL,res_filepath TEXT DEFAULT NULL,version TEXT DEFAULT NULL,belong_to_style_id TEXT DEFAULT NULL);");
        }
        if (sQLiteDatabase != null) {
            ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS watermark_style_resource_res_id_idx on watermark_style_resource(res_id)", "CREATE INDEX IF NOT EXISTS watermark_style_resource_res_name_idx on watermark_style_resource(res_name)", "CREATE INDEX IF NOT EXISTS watermark_style_resource_res_md5_idx on watermark_style_resource(res_md5)", "CREATE INDEX IF NOT EXISTS watermark_style_resource_res_url_idx on watermark_style_resource(res_url)");
        }
    }
}
