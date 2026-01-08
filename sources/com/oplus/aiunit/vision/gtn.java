package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterResourceTable.kt */
/* loaded from: classes9.dex */
public final class gtn implements rw1 {

    /* compiled from: WatermarkMasterResourceTable.kt */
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

    /* compiled from: WatermarkMasterResourceTable.kt */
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
            return "[updateDatabase] oldVersion=" + this.$oldVersion + ", newVersion=" + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.c("WatermarkMasterResourceTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.c("WatermarkMasterResourceTable", 3, new b(i, i2));
        m65.c(sQLiteDatabase, "watermark_master_resource");
        m65.g(sQLiteDatabase, "watermark_master_resource");
        kg8.b("WatermarkMasterResourceTable", 3, "CREATE TABLE IF NOT EXISTS watermark_master_resource (_id INTEGER PRIMARY KEY AUTOINCREMENT,res_name TEXT DEFAULT NULL,res_type INTEGER DEFAULT 0,res_url TEXT DEFAULT NULL UNIQUE,md5 TEXT DEFAULT NULL UNIQUE,file_path TEXT DEFAULT NULL UNIQUE,belong_to_style_id TEXT DEFAULT NULL,pop_up_res_json TEXT DEFAULT NULL,title_json TEXT DEFAULT NULL,popup_already_show INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS watermark_master_resource (_id INTEGER PRIMARY KEY AUTOINCREMENT,res_name TEXT DEFAULT NULL,res_type INTEGER DEFAULT 0,res_url TEXT DEFAULT NULL UNIQUE,md5 TEXT DEFAULT NULL UNIQUE,file_path TEXT DEFAULT NULL UNIQUE,belong_to_style_id TEXT DEFAULT NULL,pop_up_res_json TEXT DEFAULT NULL,title_json TEXT DEFAULT NULL,popup_already_show INTEGER DEFAULT 0);");
        m65.Q(sQLiteDatabase, "watermark_master_resource");
        m65.h(sQLiteDatabase, "watermark_master_resource");
    }
}
