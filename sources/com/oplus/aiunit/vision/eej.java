package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.google.common.net.HttpHeaders;
import java.util.regex.Pattern;

/* compiled from: ScanLabelMigrate.java */
/* loaded from: classes9.dex */
public final class eej extends yr1 {
    public static final String[] b = {"_id", "_data", "media_type", "invalid", "is_recycled", "scene_id", "score", "is_sync"};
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
    @SuppressLint({HttpHeaders.RANGE})
    public final ContentValues a(Cursor cursor) {
        int i2;
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        String str = strArr[0];
        contentValues.put(str, cursor.getString(cursor.getColumnIndex(str)));
        String str2 = strArr[c];
        contentValues.put(str2, cursor.getString(cursor.getColumnIndex(str2)));
        int i3 = d;
        int columnIndex = cursor.getColumnIndex(strArr[i3]);
        if (columnIndex != -1) {
            if (cursor.getInt(columnIndex) == 4) {
                i2 = 3;
            } else {
                i2 = 1;
            }
            contentValues.put(strArr[i3], Integer.valueOf(i2));
        }
        int i4 = e;
        if (cursor.getInt(cursor.getColumnIndex(strArr[i4])) == 0) {
            contentValues.put(strArr[i4], (Integer) 0);
        } else {
            contentValues.put(strArr[i4], (Integer) 2);
        }
        String str3 = strArr[f];
        zr2.b(cursor, str3, contentValues, str3);
        String str4 = strArr[g];
        zr2.b(cursor, str4, contentValues, str4);
        String str5 = strArr[h];
        contentValues.put(str5, Float.valueOf(cursor.getFloat(cursor.getColumnIndex(str5))));
        String str6 = strArr[i];
        zr2.b(cursor, str6, contentValues, str6);
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        Cursor query;
        String[] strArr = b;
        try {
            query = context.getContentResolver().query(qt8.a(), new String[]{strArr[0]}, null, null, null);
        } catch (Exception e2) {
            mq1.b("compareAndDeleteSameMedias, error: ", e2, "g_db.ScanLabelMigrate", null);
        }
        if (query == null || query.getCount() <= 0) {
            if (query != null) {
                query.close();
            }
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strArr[0]);
        sb.append(" IN ");
        sb.append("(");
        while (query.moveToNext()) {
            sb.append(query.getInt(0));
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1).append(")");
        int delete = sQLiteDatabase.delete("labels", sb.toString(), null);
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
        sb.deleteCharAt(sb.length() - 1).append(")");
        return sQLiteDatabase.delete("labels", sb.toString(), null);
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return qt8.a();
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "tags.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from labels";
        }
        return "select * from labels";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 512;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.ScanLabelMigrate";
    }
}
