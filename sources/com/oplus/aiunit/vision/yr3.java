package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncAbandonDataTable.kt */
/* loaded from: classes9.dex */
public final class yr3 implements rw1 {

    /* compiled from: CloudSyncAbandonDataTable.kt */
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

    /* compiled from: CloudSyncAbandonDataTable.kt */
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
        kg8.c("CloudSyncAbandonDataTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.c("CloudSyncAbandonDataTable", 3, new b(i, i2));
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cloud_sync_abandon_data (_global_id TEXT,_sys_version LONG,sys_unique_id TEXT,sys_protocol_version INTEGER,sys_record_type TEXT,sys_datatype INTEGER DEFAULT 0,operator_type TEXT,_sys_status INTEGER,fileds TEXT);");
        }
    }
}
