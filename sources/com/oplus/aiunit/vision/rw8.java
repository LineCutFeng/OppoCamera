package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: GeoRouteTable.java */
/* loaded from: classes9.dex */
public final class rw8 implements rw1 {
    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.GeoRouteTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.GeoRouteTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS geo_route (_id INTEGER PRIMARY KEY AUTOINCREMENT,country TEXT,province TEXT,city TEXT,district TEXT,street TEXT,street_no TEXT,address TEXT,gps_key LONG);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS geo_route_country_idx on geo_route(country)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS geo_route_province_idx on geo_route(province)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS geo_route_city_idx on geo_route(city)");
        ruc.a(sQLiteDatabase, "CREATE INDEX IF NOT EXISTS geo_route_district_idx on geo_route(district)", "CREATE INDEX IF NOT EXISTS geo_route_street_idx on geo_route(street)", "CREATE INDEX IF NOT EXISTS geo_route_street_no_idx on geo_route(street_no)", "CREATE INDEX IF NOT EXISTS geo_route_address_idx on geo_route(address)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS geo_route_gps_key_idx on geo_route(gps_key)");
    }
}
