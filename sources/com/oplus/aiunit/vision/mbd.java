package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiLanguageWordTable.kt */
/* loaded from: classes9.dex */
public final class mbd implements rw1 {

    /* compiled from: MultiLanguageWordTable.kt */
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
        kg8.c("MultiLanguageWordTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            kg8.b("MultiLanguageWordTable", 3, "CREATE TABLE IF NOT EXISTS watermark_multiLanguage_word (_id INTEGER PRIMARY KEY AUTOINCREMENT,word_id TEXT NOT NULL,lang_code TEXT DEFAULT NULL,lang_text TEXT DEFAULT NULL);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS watermark_multiLanguage_word (_id INTEGER PRIMARY KEY AUTOINCREMENT,word_id TEXT NOT NULL,lang_code TEXT DEFAULT NULL,lang_text TEXT DEFAULT NULL);");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS watermark_multiLanguage_word_word_id_idx on watermark_multiLanguage_word(word_id)");
        }
    }
}
