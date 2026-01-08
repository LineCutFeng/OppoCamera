package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ScanAbortFileMigrate.java */
/* loaded from: classes9.dex */
public final class udj extends yr1 {

    /* compiled from: ScanAbortFileMigrate.java */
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
            StringBuilder D = m65.D("file_name", list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            udj.this.f12678a += this.d.delete("abort_file", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: ScanAbortFileMigrate.java */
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
            StringBuilder D = m65.D("file_name", list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            udj.this.f12678a += this.d.delete("abort_file", D.toString(), strArr);
            return new ArrayList();
        }
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("file_name", cursor.getString(0));
        contentValues.put("abort_count", Integer.valueOf(cursor.getInt(1)));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        this.f12678a = 0;
        try {
            Cursor query = context.getContentResolver().query(g(), new String[]{"file_name"}, null, null, null);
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
        } catch (Exception e) {
            mq1.b("compareAndDeleteSameMedias, error: ", e, "g_db.ScanAbortFileMigrate", null);
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr) {
        this.f12678a = 0;
        if (contentValuesArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (ContentValues contentValues : contentValuesArr) {
                arrayList.add(contentValues.getAsString("file_name"));
            }
            new b(arrayList, sQLiteDatabase).a();
        }
        return this.f12678a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return Uri.parse("content://com.oplus.gallery.database.provider.gallery/scan_abort_file");
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "tags.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from abort_file";
        }
        return "select file_name,abort_count from abort_file";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 4096;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.ScanAbortFileMigrate";
    }
}
