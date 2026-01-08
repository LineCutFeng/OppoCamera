package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonalInfoCollectionColumnsConfigTable.kt */
/* loaded from: classes9.dex */
public final class g3f implements rw1 {

    /* compiled from: PersonalInfoCollectionColumnsConfigTable.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateDatabase db is null.";
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Unit unit;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS personal_info_collection (_id INTEGER PRIMARY KEY AUTOINCREMENT,field_name TEXT NOT NULL,date_ymd INTEGER,file_name_cn TEXT,file_name_en TEXT,field_name_list TEXT,date_millis LONG DEFAULT 0,request_count INTEGER DEFAULT 0);");
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.P("PersonalInfoCollectionColumnsConfigTable", null, a.INSTANCE, 2);
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
