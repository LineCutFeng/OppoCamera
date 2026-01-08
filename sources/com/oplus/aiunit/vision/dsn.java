package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkGuidePopTable.kt */
/* loaded from: classes9.dex */
public final class dsn implements rw1 {

    /* compiled from: WatermarkGuidePopTable.kt */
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
        kg8.c("WatermarkGuidePopTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            kg8.b("WatermarkGuidePopTable", 3, "CREATE TABLE IF NOT EXISTS watermark_guide_pop (_id INTEGER PRIMARY KEY AUTOINCREMENT,guide_pop_id TEXT NOT NULL UNIQUE,picture_url TEXT DEFAULT NULL,picture_filepath TEXT DEFAULT NULL,picture_md5 TEXT DEFAULT NULL,title_text_id TEXT DEFAULT NULL,description_text_id TEXT DEFAULT NULL,confirm_text_id TEXT DEFAULT NULL,version TEXT DEFAULT NULL,has_shown INTEGER DEFAULT 0);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS watermark_guide_pop (_id INTEGER PRIMARY KEY AUTOINCREMENT,guide_pop_id TEXT NOT NULL UNIQUE,picture_url TEXT DEFAULT NULL,picture_filepath TEXT DEFAULT NULL,picture_md5 TEXT DEFAULT NULL,title_text_id TEXT DEFAULT NULL,description_text_id TEXT DEFAULT NULL,confirm_text_id TEXT DEFAULT NULL,version TEXT DEFAULT NULL,has_shown INTEGER DEFAULT 0);");
        }
    }
}
