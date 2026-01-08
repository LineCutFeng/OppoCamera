package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiRouteTable.kt */
/* loaded from: classes9.dex */
public final class ngh implements rw1 {

    /* compiled from: PoiRouteTable.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $columnName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$columnName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("Added column "), this.$columnName, " to poi_route");
        }
    }

    /* compiled from: PoiRouteTable.kt */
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
            return "downDatabase oldVersion: " + this.$oldVersion + ", newVersion: " + this.$newVersion;
        }
    }

    /* compiled from: PoiRouteTable.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $newVersion;
        final /* synthetic */ int $oldVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(0);
            this.$oldVersion = i;
            this.$newVersion = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateDatabase oldVersion: " + this.$oldVersion + ", newVersion: " + this.$newVersion;
        }
    }

    public static void a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        m65.i(sQLiteDatabase, "ALTER TABLE poi_route ADD COLUMN " + str + str2);
        kg8.c("g_db.PoiRouteTable", 3, new a(str));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.H("g_db.PoiRouteTable", 3, new b(i, i2));
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
        kg8.c("g_db.PoiRouteTable", 3, new c(i, i2));
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS poi_route (_id INTEGER PRIMARY KEY AUTOINCREMENT,latitude DOUBLE,longitude DOUBLE,gps_key LONG,poi_hash LONG,radius INTEGER,name TEXT,alias TEXT,address TEXT,locale TEXT,language TEXT);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS poi_route_name_idx on poi_route(name)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS poi_route_alias_idx on poi_route(alias)");
        ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS poi_route_address_idx on poi_route(address)", "CREATE INDEX IF NOT EXISTS poi_route_locale_idx on poi_route(name)", "CREATE INDEX IF NOT EXISTS poi_route_language_idx on poi_route(address)", "CREATE INDEX IF NOT EXISTS poi_route_latitude_idx on poi_route(latitude)");
        ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS poi_route_longitude_idx on poi_route(longitude)", "CREATE INDEX IF NOT EXISTS poi_route_gps_key_idx on poi_route(gps_key)", "CREATE INDEX IF NOT EXISTS poi_route_poi_hash_idx on poi_route(poi_hash)", "CREATE INDEX IF NOT EXISTS poi_route_radius_idx on poi_route(radius)");
        if (i < 809 && i2 >= 809) {
            a(sQLiteDatabase, "poi_id", " TEXT");
            a(sQLiteDatabase, "poi_type", " TEXT");
            a(sQLiteDatabase, "poi_type_version", " TEXT");
            a(sQLiteDatabase, "poi_enable", " INTEGER");
            a(sQLiteDatabase, "poi_addr_type", " INTEGER");
        }
    }
}
