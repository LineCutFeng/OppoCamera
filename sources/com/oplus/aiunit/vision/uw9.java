package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthTable.kt */
/* loaded from: classes9.dex */
public final class uw9 implements rw1 {

    /* compiled from: HealthTable.kt */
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
            return "downDatabase, oldVersion=" + this.$oldVersion + ", newVersion=" + this.$newVersion;
        }
    }

    /* compiled from: HealthTable.kt */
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
            return "updateDatabase, oldVersion: " + this.$oldVersion + ", newVersion: " + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("HealthTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("HealthTable", 3, new b(i, i2));
        if (sQLiteDatabase != null) {
            ruc.a(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS scan_health (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT,media_type INTEGER,is_health INTEGER DEFAULT 0,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,scan_date LONG,is_manual INTEGER DEFAULT 0,manual_date LONG,model_version TEXT);", "CREATE INDEX IF NOT EXISTS scan_health__data_idx on scan_health(_data)", "CREATE INDEX IF NOT EXISTS scan_health_invalid_is_recycled_is_health_idx on scan_health(invalid,is_recycled,is_health)", "CREATE TRIGGER IF NOT EXISTS scan_health_update_sync_local_media_data AFTER UPDATE OF _original_data ON local_media BEGIN  UPDATE scan_health SET _data = new._original_data WHERE _data = old._original_data; END");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS scan_health_update_sync_local_media_invalid AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE scan_health SET invalid = new.invalid WHERE _data = new._original_data; END");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS scan_health_update_sync_local_media_is_trashed AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE scan_health SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS scan_health_delete_sync_local_media_delete_item AFTER DELETE ON local_media BEGIN  DELETE FROM scan_health WHERE _data = old._original_data; END");
        }
    }
}
