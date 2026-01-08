package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScanCaptionTable.kt */
/* loaded from: classes9.dex */
public final class zdj implements rw1 {

    /* compiled from: ScanCaptionTable.kt */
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

    /* compiled from: ScanCaptionTable.kt */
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
            return "updateDatabase, oldVersion=" + this.$oldVersion + ", newVersion=" + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("ScanCaptionTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("ScanCaptionTable", 3, new b(i, i2));
        if (sQLiteDatabase != null) {
            ruc.a(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS scan_caption (_id INTEGER PRIMARY KEY AUTOINCREMENT,local_media_table_id LONG,_data TEXT,datetaken LONG,festival TEXT,gps_key LONG DEFAULT 0,location TEXT,poi_name TEXT,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,scan_state INTEGER,caption_content0 TEXT,caption_content1 TEXT,caption_content2 TEXT,caption_content3 TEXT,embedding_content0 TEXT,embedding_content1 TEXT,embedding_content2 TEXT,embedding_content3 TEXT,caption_version TEXT,embedding_version TEXT);", "CREATE INDEX IF NOT EXISTS scan_caption_local_media_table_id_idx on scan_caption(local_media_table_id)", "CREATE INDEX IF NOT EXISTS scan_caption__data_idx on scan_caption(_data)", "CREATE INDEX IF NOT EXISTS scan_caption_datetaken_idx on scan_caption(datetaken)");
            ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS scan_caption_gps_key_idx on scan_caption(gps_key)", "CREATE INDEX IF NOT EXISTS scan_caption_location_idx on scan_caption(location)", "CREATE INDEX IF NOT EXISTS scan_caption_invalid_idx on scan_caption(invalid)", "CREATE INDEX IF NOT EXISTS scan_caption_is_recycled_idx on scan_caption(is_recycled)");
            ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS scan_caption_scan_state_idx on scan_caption(scan_state)", "CREATE INDEX IF NOT EXISTS scan_caption_embedding_version_idx on scan_caption(embedding_version)", "CREATE TRIGGER IF NOT EXISTS  caption_data_sync_with_gallery_media_original_data  AFTER UPDATE OF _original_data ON local_media BEGIN  UPDATE scan_caption SET _data = new._original_data WHERE _data = old._original_data; END", "CREATE TRIGGER IF NOT EXISTS  caption_invalid_sync_with_gallery_media_invalid  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE scan_caption SET invalid = new.invalid WHERE _data = new._original_data; END");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  caption_is_recycled_sync_with_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE scan_caption SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
        }
    }
}
