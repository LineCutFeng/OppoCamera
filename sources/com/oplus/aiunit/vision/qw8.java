package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.regex.Pattern;

/* compiled from: GeoRouteMigrate.java */
/* loaded from: classes9.dex */
public final class qw8 extends yr1 {
    public static final String[] b = {"country", NearFieldEvent.BUNDLE_KEY_PROVINCE, NearFieldEvent.BUNDLE_KEY_CITY, "district", "street", "street_no", GalleryOpenProvider.COLUMN_ADDRESS, "gps_key"};
    public static final int c = 1;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;

    static {
        Pattern pattern = m65.f7057a;
        int i2 = 1 + 1;
        d = i2;
        int i3 = i2 + 1;
        e = i3;
        int i4 = i3 + 1;
        f = i4;
        int i5 = i4 + 1;
        g = i5;
        int i6 = i5 + 1;
        h = i6;
        i = i6 + 1;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        contentValues.put(strArr[0], cursor.getString(0));
        int i2 = c;
        contentValues.put(strArr[i2], cursor.getString(i2));
        int i3 = d;
        contentValues.put(strArr[i3], cursor.getString(i3));
        int i4 = e;
        contentValues.put(strArr[i4], cursor.getString(i4));
        int i5 = f;
        contentValues.put(strArr[i5], cursor.getString(i5));
        int i6 = g;
        contentValues.put(strArr[i6], cursor.getString(i6));
        int i7 = h;
        contentValues.put(strArr[i7], cursor.getString(i7));
        int i8 = i;
        contentValues.put(strArr[i8], Long.valueOf(cursor.getLong(i8)));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final boolean c(Context context) {
        if (super.n(context) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        Cursor query;
        try {
            query = context.getContentResolver().query(g(), new String[]{b[i]}, null, null, null);
        } catch (Exception e2) {
            mq1.b("compareAndDeleteSameMedias, error: ", e2, "g_db.GeoRouteMigrate", null);
        }
        if (query == null || query.getCount() <= 0) {
            if (query != null) {
                query.close();
            }
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gpskey");
        sb.append(" IN ");
        sb.append("(");
        while (query.moveToNext()) {
            sb.append(query.getLong(0));
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1).append(")");
        int delete = sQLiteDatabase.delete("geo_mapping", sb.toString(), null);
        query.close();
        return delete;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        if (contentValuesArr.length <= 0) {
            return 0;
        }
        StringBuilder a2 = wdo.a("gpskey IN (");
        for (ContentValues contentValues : contentValuesArr) {
            a2.append(contentValues.getAsLong(b[i]));
            a2.append(",");
        }
        a2.deleteCharAt(a2.length() - 1).append(")");
        return sQLiteDatabase.delete("geo_mapping", a2.toString(), null);
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return Uri.parse("content://com.oplus.gallery.database.provider.gallery/geo_route");
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "geo.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from geo_mapping";
        }
        return "select country,province,city,district,street,geo_route.street_number as street_no,address,geo_mapping.gpskey as gps_key from geo_route inner join geo_mapping on geo_route._id = geo_mapping.geo_id";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 16;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.GeoRouteMigrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int m(Context context) {
        int m = super.m(context);
        hkb hkb = new hkb();
        if (!c(context)) {
            return m + hkb.m(context);
        }
        return m;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int n(Context context) {
        int n = new hkb().n(context) + super.n(context);
        hx2.b("all needMigrateCount, count: ", n, "g_db.GeoRouteMigrate");
        return n;
    }
}
