package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScanOcrEmbeddingTable.kt */
/* loaded from: classes9.dex */
public final class iej implements rw1 {

    /* compiled from: ScanOcrEmbeddingTable.kt */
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

    /* compiled from: ScanOcrEmbeddingTable.kt */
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
        kg8.c("ScanOcrEmbeddingTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("ScanOcrEmbeddingTable", 3, new b(i, i2));
        if (sQLiteDatabase != null) {
            ruc.a(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS scan_ocr_embedding (_id INTEGER PRIMARY KEY AUTOINCREMENT,media_id INTEGER UNIQUE,local_media_table_id LONG,_data TEXT,media_type INTEGER,invalid INTEGER DEFAULT 0,is_recycled INTEGER DEFAULT 0,version TEXT,scan_state INTEGER,datetaken LONG);", "CREATE INDEX IF NOT EXISTS scan_ocr_embedding__data_idx on scan_ocr_embedding(_data)", "CREATE INDEX IF NOT EXISTS scan_ocr_embedding_media_id_idx on scan_ocr_embedding(media_id)", "CREATE INDEX IF NOT EXISTS scan_ocr_embedding_local_media_table_id_idx on scan_ocr_embedding(local_media_table_id)");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  ocrembedding_data_sync_with_gallery_media_original_data  AFTER UPDATE OF _original_data ON local_media BEGIN  UPDATE scan_ocr_embedding SET _data = new._original_data WHERE _data = old._original_data; END");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  ocrembedding_invalid_sync_with_gallery_media_invalid  AFTER UPDATE OF invalid ON local_media BEGIN  UPDATE scan_ocr_embedding SET invalid = new.invalid WHERE _data = new._original_data; END");
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  ocrembedding_is_recycled_sync_with_gallery_media_is_trashed  AFTER UPDATE OF is_trashed ON local_media BEGIN  UPDATE scan_ocr_embedding SET is_recycled = new.is_trashed WHERE _data = new._original_data; END");
        }
    }
}
