package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import java.util.regex.Pattern;

/* compiled from: OtherAlbumSetMigrate.java */
/* loaded from: classes9.dex */
public final class zke extends yr1 {
    public static final String[] b = {"bucket_id", "attribute"};
    public static final int c = 1;

    static {
        Pattern pattern = m65.f7057a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        contentValues.put(strArr[0], Integer.valueOf(cursor.getInt(0)));
        int i = c;
        contentValues.put(strArr[i], Integer.valueOf(cursor.getInt(i)));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        Cursor query;
        String[] strArr = b;
        try {
            query = context.getContentResolver().query(Uri.parse("content://com.oplus.gallery.database.provider.gallery/other_album_set"), new String[]{strArr[0]}, null, null, null);
        } catch (Exception e) {
            mq1.b("compareAndDeleteSameMedias, error: ", e, "g_db.OtherAlbumSetMigrate", null);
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
        int delete = sQLiteDatabase.delete("albumset_user_set", sb.toString(), null);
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
        return sQLiteDatabase.delete("albumset_user_set", sb.toString(), null);
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int f(Context context) {
        return 100;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return Uri.parse("content://com.oplus.gallery.database.provider.gallery/other_album_set");
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "albums.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from albumset_user_set";
        }
        return "select bucket_id,attribute from albumset_user_set";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 4;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.OtherAlbumSetMigrate";
    }
}
