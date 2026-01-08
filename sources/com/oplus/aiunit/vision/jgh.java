package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiGridTable.kt */
/* loaded from: classes9.dex */
public final class jgh implements rw1 {

    /* compiled from: PoiGridTable.kt */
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

    /* compiled from: PoiGridTable.kt */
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
            return "updateDatabase oldVersion: " + this.$oldVersion + ", newVersion: " + this.$newVersion;
        }
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.H("g_db.PoiGridRouteTable", 3, new a(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.c("g_db.PoiGridRouteTable", 3, new b(i, i2));
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS poi_grid_route (_id INTEGER PRIMARY KEY AUTOINCREMENT,gps_key LONG,poi_id INTEGER);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS poi_grid_route_gps_key_idx on poi_grid_route(gps_key)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS poi_grid_route_poi_id_idx on poi_grid_route(poi_id)");
        if (i < 1527 && i2 >= 1527) {
            m65.i(sQLiteDatabase, "ALTER TABLE poi_grid_route ADD COLUMN model_version INTEGER");
        }
    }
}
