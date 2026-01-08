package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LabelDicTable.kt */
/* loaded from: classes9.dex */
public final class yhb implements rw1 {

    /* compiled from: LabelDicTable.kt */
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
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS label_dic (_id INTEGER PRIMARY KEY AUTOINCREMENT,scene_id INTEGER NOT NULL,name TEXT NOT NULL,keyword TEXT,parent_ids TEXT,child_ids TEXT,synonym_ids TEXT,is_show INTEGER,dic_type INTEGER);");
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.P("LabelDicTable", null, a.INSTANCE, 2);
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
