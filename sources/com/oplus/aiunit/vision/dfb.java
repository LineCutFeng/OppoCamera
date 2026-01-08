package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: KeyValueStoreTable.kt */
/* loaded from: classes9.dex */
public final class dfb implements rw1 {

    /* compiled from: KeyValueStoreTable.kt */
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
            return "downDatabase oldVersion: " + this.$oldVersion + ", newVersion: " + this.$newVersion;
        }
    }

    /* compiled from: KeyValueStoreTable.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $newVersion;
        final /* synthetic */ int $oldVersion;
        final /* synthetic */ String $sql;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2, String str) {
            super(0);
            this.$oldVersion = i;
            this.$newVersion = i2;
            this.$sql = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateDatabase oldVersion: " + this.$oldVersion + ", newVersion: " + this.$newVersion + ", sql = " + this.$sql;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("KeyValueStoreTable", 5, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE  TABLE IF NOT EXISTS key_value_store (_id INTEGER PRIMARY KEY AUTOINCREMENT,key TEXT NOT NULL UNIQUE,value TEXT ) ");
        }
        kg8.c("KeyValueStoreTable", 5, new b(i, i2, "CREATE  TABLE IF NOT EXISTS key_value_store (_id INTEGER PRIMARY KEY AUTOINCREMENT,key TEXT NOT NULL UNIQUE,value TEXT ) "));
    }
}
