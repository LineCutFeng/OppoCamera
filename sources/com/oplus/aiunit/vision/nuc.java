package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: MemoriesMigrate.java */
/* loaded from: classes9.dex */
public final class nuc extends yr1 {
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final int m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;
    public static final int r;
    public static final int s;
    public static final int v;
    public static final int w;
    public static final int x;
    public static final int y;
    public static final int z;
    public static final String[] b = {"_id", "name", "type", "taken", "is_deleted", "group_id", "country", NearFieldEvent.BUNDLE_KEY_CITY, "is_foreign", AppUseTimeEvent.BUNDLE_KEY_START_TIME, AppUseTimeEvent.BUNDLE_KEY_END_TIME, "cover_path", "theme", "music", "latitude", "longitude", "name_type", "is_notice"};
    public static final int c = 1;
    public static final String[] t = {"_data", "invalid", "is_recycled", "set_id", "is_cover", "in_video", "tag_id"};
    public static final int u = 1;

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
        int i7 = i6 + 1;
        i = i7;
        int i8 = i7 + 1;
        j = i8;
        int i9 = i8 + 1;
        k = i9;
        int i10 = i9 + 1;
        l = i10;
        int i11 = i10 + 1;
        m = i11;
        int i12 = i11 + 1;
        n = i12;
        int i13 = i12 + 1;
        o = i13;
        int i14 = i13 + 1;
        p = i14;
        int i15 = i14 + 1;
        q = i15;
        int i16 = i15 + 1;
        r = i16;
        s = i16 + 1;
        int i17 = 1 + 1;
        v = i17;
        int i18 = i17 + 1;
        w = i18;
        int i19 = i18 + 1;
        x = i19;
        int i20 = i19 + 1;
        y = i20;
        z = i20 + 1;
    }

    public static ArrayList p(Cursor cursor) {
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        if (cursor2 != null && cursor.getCount() > 0) {
            String[] strArr = t;
            int columnIndex = cursor2.getColumnIndex(strArr[0]);
            int i2 = u;
            int columnIndex2 = cursor2.getColumnIndex(strArr[i2]);
            int i3 = v;
            int columnIndex3 = cursor2.getColumnIndex(strArr[i3]);
            int i4 = w;
            int columnIndex4 = cursor2.getColumnIndex(strArr[i4]);
            int i5 = x;
            int columnIndex5 = cursor2.getColumnIndex(strArr[i5]);
            int i6 = y;
            int columnIndex6 = cursor2.getColumnIndex(strArr[i6]);
            int i7 = z;
            int columnIndex7 = cursor2.getColumnIndex(strArr[i7]);
            while (cursor.moveToNext()) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(strArr[0], cursor2.getString(columnIndex));
                if (cursor2.getInt(columnIndex2) == 0) {
                    contentValues.put(strArr[i2], (Integer) 0);
                } else {
                    contentValues.put(strArr[i2], (Integer) 2);
                }
                contentValues.put(strArr[i3], Integer.valueOf(cursor2.getInt(columnIndex3)));
                contentValues.put(strArr[i4], Integer.valueOf(cursor2.getInt(columnIndex4)));
                contentValues.put(strArr[i5], Integer.valueOf(cursor2.getInt(columnIndex5)));
                contentValues.put(strArr[i6], Integer.valueOf(cursor2.getInt(columnIndex6)));
                contentValues.put(strArr[i7], Integer.valueOf(cursor2.getInt(columnIndex7)));
                arrayList.add(contentValues);
                arrayList = arrayList;
                columnIndex7 = columnIndex7;
                i7 = i7;
                cursor2 = cursor;
            }
        }
        return arrayList;
    }

    public static ArrayList q(SQLiteDatabase sQLiteDatabase, int i2) {
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select _data,invalid,is_recycled,set_id,is_cover,in_video,tag_id from mediameta,setmap where mediameta._id=setmap.media_id and set_id = " + i2, null);
            ArrayList p2 = p(rawQuery);
            if (rawQuery != null) {
                rawQuery.close();
            }
            return p2;
        } catch (Exception e2) {
            mq1.b("querySetmapOldTable, error: ", e2, "g_db.MemoriesMigrate", null);
            throw e2;
        }
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        contentValues.put(strArr[0], Integer.valueOf(cursor.getInt(0)));
        int i2 = c;
        contentValues.put(strArr[i2], cursor.getString(i2));
        int i3 = d;
        contentValues.put(strArr[i3], Integer.valueOf(cursor.getInt(i3)));
        int i4 = e;
        contentValues.put(strArr[i4], Long.valueOf(cursor.getLong(i4)));
        int i5 = f;
        contentValues.put(strArr[i5], Integer.valueOf(cursor.getInt(i5)));
        int i6 = g;
        contentValues.put(strArr[i6], cursor.getString(i6));
        int i7 = h;
        contentValues.put(strArr[i7], cursor.getString(i7));
        int i8 = i;
        contentValues.put(strArr[i8], cursor.getString(i8));
        int i9 = j;
        contentValues.put(strArr[i9], Integer.valueOf(cursor.getInt(i9)));
        int i10 = k;
        contentValues.put(strArr[i10], Long.valueOf(cursor.getLong(i10)));
        int i11 = l;
        contentValues.put(strArr[i11], Long.valueOf(cursor.getLong(i11)));
        int i12 = m;
        contentValues.put(strArr[i12], cursor.getString(i12));
        int i13 = n;
        contentValues.put(strArr[i13], cursor.getString(i13));
        int i14 = o;
        contentValues.put(strArr[i14], cursor.getString(i14));
        int i15 = p;
        contentValues.put(strArr[i15], Float.valueOf(cursor.getFloat(i15)));
        int i16 = q;
        contentValues.put(strArr[i16], Float.valueOf(cursor.getFloat(i16)));
        int i17 = r;
        contentValues.put(strArr[i17], Integer.valueOf(cursor.getInt(i17)));
        int i18 = s;
        contentValues.put(strArr[i18], Integer.valueOf(cursor.getInt(i18)));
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
        String[] strArr = b;
        try {
            query = context.getContentResolver().query(kt8.a(), new String[]{strArr[0]}, null, null, null);
        } catch (Exception e2) {
            mq1.b("compareAndDeleteSameMedias, error: ", e2, "g_db.MemoriesMigrate", null);
        }
        if (query == null || query.getCount() <= 0) {
            if (query != null) {
                query.close();
            }
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strArr[0]);
        sb.append(" IN (");
        while (query.moveToNext()) {
            sb.append(query.getInt(0));
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(")");
        int delete = sQLiteDatabase.delete("metaset", sb.toString(), null);
        query.close();
        return delete;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        if (contentValuesArr.length <= 0) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArr = b;
        sb.append(strArr[0]);
        sb.append(" IN (");
        for (ContentValues contentValues : contentValuesArr) {
            sb.append(contentValues.getAsInteger(strArr[0]));
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(")");
        kg8.e("g_db.MemoriesMigrate", "deleteOldMedias, where: " + sb.toString(), null);
        return sQLiteDatabase.delete("metaset", sb.toString(), null);
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return kt8.a();
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "memories.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z2) {
        if (z2) {
            return "select count(*) from metaset";
        }
        return "select _id,m_name,m_type,m_taken,m_is_deleted,m_group_id,m_country,m_city,m_is_foreign,m_start_time,m_end_time,m_cover_path,m_theme,m_music,m_latitude,m_longitude,m_name_type,m_is_notice from metaset";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 64;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.MemoriesMigrate";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int l(Context context, SQLiteDatabase sQLiteDatabase, ArrayList<ContentValues> arrayList) {
        ContentResolver contentResolver;
        Exception e2;
        int i2;
        long currentTimeMillis;
        int intValue;
        ArrayList q2;
        Uri insert;
        int bulkInsert;
        StringBuilder sb;
        int i3 = 0;
        if (arrayList.isEmpty()) {
            kg8.K("g_db.MemoriesMigrate", "insertOrUpdate, toValues is empty.", null);
            return 0;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        ContentResolver contentResolver2 = context.getContentResolver();
        int i4 = 0;
        while (!arrayList.isEmpty()) {
            ContentValues remove = arrayList.remove(i4);
            if (remove != null) {
                try {
                    currentTimeMillis = System.currentTimeMillis();
                    intValue = remove.getAsInteger(b[i4]).intValue();
                    q2 = q(sQLiteDatabase, intValue);
                    insert = contentResolver2.insert(kt8.a(), remove);
                    bulkInsert = contentResolver2.bulkInsert(mt8.a(), m65.N(q2.size(), q2));
                    sb = new StringBuilder();
                    contentResolver = contentResolver2;
                } catch (Exception e3) {
                    e2 = e3;
                    contentResolver = contentResolver2;
                }
                try {
                    sb.append("insertOrUpdate, insertCount: ");
                    sb.append(bulkInsert);
                    sb.append(", setId: ");
                    sb.append(intValue);
                    sb.append(", size: ");
                    sb.append(q2.size());
                    sb.append(", set and map time: ");
                    sb.append(System.currentTimeMillis() - currentTimeMillis);
                    kg8.e("g_db.MemoriesMigrate", sb.toString(), null);
                    if (insert != null) {
                        long currentTimeMillis3 = System.currentTimeMillis();
                        kg8.e("g_db.MemoriesMigrate", "insertOrUpdate, delTime: " + (System.currentTimeMillis() - currentTimeMillis3) + ", deleteCount: " + e(context, sQLiteDatabase, new ContentValues[]{remove}) + ", batchCount: " + f(context), null);
                        i3++;
                        r0d.c(64, context);
                    }
                    i4 = 0;
                } catch (Exception e4) {
                    e2 = e4;
                    if (r0d.e(64, context) >= 3) {
                        i2 = 0;
                        e(context, sQLiteDatabase, new ContentValues[]{remove});
                        r0d.c(64, context);
                    } else {
                        i2 = 0;
                    }
                    kg8.o("g_db.MemoriesMigrate", "insertOrUpdate, error: ", e2);
                    i4 = i2;
                    contentResolver2 = contentResolver;
                }
                contentResolver2 = contentResolver;
            }
        }
        if (i3 > 0) {
            context.getContentResolver().notifyChange(kt8.a(), null);
            context.getContentResolver().notifyChange(mt8.a(), null);
        }
        xn.c(currentTimeMillis2, be8.a("insertOrUpdate, migrateCnt: ", i3, ", migrate time: "), "g_db.MemoriesMigrate", null);
        return i3;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int m(Context context) {
        int m2 = super.m(context);
        qmc qmc = new qmc();
        if (!c(context)) {
            return m2 + qmc.m(context);
        }
        return m2;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int n(Context context) {
        int n2 = new qmc().n(context) + super.n(context);
        hx2.b("all needMigrateCount, count: ", n2, "g_db.MemoriesMigrate");
        return n2;
    }
}
