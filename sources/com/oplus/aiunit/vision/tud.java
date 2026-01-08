package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: OcrPagesMigrate.java */
/* loaded from: classes9.dex */
public final class tud extends yr1 {
    public static final String[] b = {"_data", "invalid", "is_recycled", "content", "is_sync"};
    public static final int c = 1;
    public static final int d;
    public static final int e;
    public static final int f;

    /* compiled from: OcrPagesMigrate.java */
    /* loaded from: classes9.dex */
    public class a extends mz1<String> {
        public final /* synthetic */ SQLiteDatabase d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList, SQLiteDatabase sQLiteDatabase) {
            super(arrayList, 999);
            this.d = sQLiteDatabase;
        }

        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            StringBuilder D = m65.D(tud.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            tud.this.f12678a += this.d.delete("pages", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: OcrPagesMigrate.java */
    /* loaded from: classes9.dex */
    public class b extends mz1<String> {
        public final /* synthetic */ SQLiteDatabase d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ArrayList arrayList, SQLiteDatabase sQLiteDatabase) {
            super(arrayList, 999);
            this.d = sQLiteDatabase;
        }

        @Override // com.oplus.aiunit.vision.mz1
        public final List<String> b(List<? extends String> list) {
            StringBuilder D = m65.D(tud.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            tud.this.f12678a += this.d.delete("pages", D.toString(), strArr);
            return new ArrayList();
        }
    }

    static {
        Pattern pattern = m65.f7057a;
        int i = 1 + 1;
        d = i;
        int i2 = i + 1;
        e = i2;
        f = i2 + 1;
    }

    @Override // com.oplus.aiunit.vision.yr1
    @SuppressLint({HttpHeaders.RANGE})
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        String str = strArr[0];
        contentValues.put(str, cursor.getString(cursor.getColumnIndex(str)));
        int i = c;
        if (cursor.getInt(cursor.getColumnIndex(strArr[i])) == 0) {
            contentValues.put(strArr[i], (Integer) 0);
        } else {
            contentValues.put(strArr[i], (Integer) 2);
        }
        String str2 = strArr[d];
        zr2.b(cursor, str2, contentValues, str2);
        String str3 = strArr[e];
        contentValues.put(str3, cursor.getString(cursor.getColumnIndex(str3)));
        String str4 = strArr[f];
        zr2.b(cursor, str4, contentValues, str4);
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        this.f12678a = 0;
        try {
            Cursor query = context.getContentResolver().query(Uri.parse("content://com.oplus.gallery.database.provider.gallery/ocr_pages_v2"), new String[]{b[0]}, null, null, null);
            if (query != null && query.getCount() > 0) {
                ArrayList arrayList = new ArrayList();
                while (query.moveToNext()) {
                    arrayList.add(query.getString(0));
                }
                new a(arrayList, sQLiteDatabase).a();
            }
            if (query != null) {
                query.close();
            }
        } catch (Exception e2) {
            mq1.b("compareAndDeleteSameMedias, error: ", e2, "g_db.OcrPagesMigrate", null);
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        this.f12678a = 0;
        if (contentValuesArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (ContentValues contentValues : contentValuesArr) {
                arrayList.add(contentValues.getAsString(b[0]));
            }
            new b(arrayList, sQLiteDatabase).a();
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return Uri.parse("content://com.oplus.gallery.database.provider.gallery/ocr_pages_v2");
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "ocr.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from pages";
        }
        return "select _data,invalid,is_recycled,content,is_sync from pages";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 1024;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.OcrPagesMigrate";
    }
}
