package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonalInfoCollectionTable.kt */
/* loaded from: classes9.dex */
public final class j3f implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.b("PersonalInfoCollectionTable", 3, "downDatabase, oldVersion=" + i + ", newVersion=" + i2);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.b("PersonalInfoCollectionTable", 3, "updateDatabase, oldVersion=" + i + ", newVersion=" + i2);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS personal_info_collection (_id INTEGER PRIMARY KEY AUTOINCREMENT,field_name TEXT NOT NULL,date_ymd INTEGER,file_name_cn TEXT,file_name_en TEXT,field_name_list TEXT,date_millis LONG DEFAULT 0,request_count INTEGER DEFAULT 0);");
    }
}
