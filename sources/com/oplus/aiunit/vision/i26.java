package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoTable.kt */
/* loaded from: classes9.dex */
public final class i26 implements rw1 {

    /* compiled from: EditInfoTable.kt */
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

    /* compiled from: EditInfoTable.kt */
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
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.i("ProjectSaveTable", new a(i, i2), 2);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.i("ProjectSaveTable", new b(i, i2), 2);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS edit_info (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT NOT NULL UNIQUE COLLATE NOCASE,_original_data TEXT COLLATE NOCASE,content_edit_data TEXT COLLATE NOCASE,invalid INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS edit_info__data_idx on edit_info(_data)");
        if (i < 16003001) {
            m65.i(sQLiteDatabase, "ALTER TABLE edit_info ADD COLUMN origin_res_dir TEXT COLLATE NOCASE");
        }
    }
}
