package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: AppendToAlbumMigrate.java */
/* loaded from: classes9.dex */
public final class n51 extends yr1 {
    public static final String[] b = {"_data", "state", TypedValues.AttributesType.S_TARGET};
    public static final int c = 1;
    public static final int d = 1 + 1;

    /* compiled from: AppendToAlbumMigrate.java */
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
            StringBuilder D = m65.D(n51.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            n51.this.f12678a += this.d.delete("mediameta", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: AppendToAlbumMigrate.java */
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
            StringBuilder D = m65.D(n51.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            n51.this.f12678a += this.d.delete("mediameta", D.toString(), strArr);
            return new ArrayList();
        }
    }

    static {
        Pattern pattern = m65.f7057a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        contentValues.put(strArr[0], cursor.getString(0));
        int i = c;
        contentValues.put(strArr[i], Integer.valueOf(cursor.getInt(i)));
        int i2 = d;
        contentValues.put(strArr[i2], cursor.getString(i2));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        this.f12678a = 0;
        try {
            Cursor query = context.getContentResolver().query(g(), new String[]{b[0]}, null, null, null);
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
            mq1.b("compareAndDeleteSameMedias, error: ", e, "g_db.AppendToAlbumMigrate", null);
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
    public final int f(Context context) {
        int b2 = r0d.b(8, context);
        if (b2 > 0) {
            return 100 / (b2 + 1);
        }
        return 100;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return Uri.parse("content://com.oplus.gallery.database.provider.gallery/append_to_album");
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "movebackup.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from mediameta";
        }
        return "select _data,state,target_file_path from mediameta";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 8;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.AppendToAlbumMigrate";
    }
}
