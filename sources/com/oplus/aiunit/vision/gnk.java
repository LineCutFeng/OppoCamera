package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: SimilarFeatureTable.kt */
/* loaded from: classes9.dex */
public final class gnk implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS similar_feature (_data TEXT PRIMARY KEY,feature BLOB);");
            if (i < 1308) {
                sQLiteDatabase.execSQL("ALTER TABLE similar_feature ADD COLUMN feature_version INTEGER");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
