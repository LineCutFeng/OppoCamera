package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.google.common.net.HttpHeaders;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: SearchHistoryMigrate.java */
/* loaded from: classes9.dex */
public final class mjj extends yr1 {
    public static final String[] b = {"display1", AIAskManager.KEY_QUERY, FFmpegMediaMetadataRetriever.METADATA_KEY_DATE};
    public static final int c = 1;
    public static final int d = 1 + 1;

    /* compiled from: SearchHistoryMigrate.java */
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
            StringBuilder D = m65.D(mjj.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            mjj.this.f12678a += this.d.delete("suggestions", D.toString(), strArr);
            return new ArrayList();
        }
    }

    /* compiled from: SearchHistoryMigrate.java */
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
            StringBuilder D = m65.D(mjj.b[0], list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            mjj.this.f12678a += this.d.delete("suggestions", D.toString(), strArr);
            return new ArrayList();
        }
    }

    static {
        Pattern pattern = m65.f7057a;
    }

    @Override // com.oplus.aiunit.vision.yr1
    @SuppressLint({HttpHeaders.RANGE})
    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = b;
        String str = strArr[0];
        contentValues.put(str, cursor.getString(cursor.getColumnIndex(str)));
        String str2 = strArr[c];
        contentValues.put(str2, cursor.getString(cursor.getColumnIndex(str2)));
        String str3 = strArr[d];
        contentValues.put(str3, Long.valueOf(cursor.getLong(cursor.getColumnIndex(str3))));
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
            mq1.b("compareAndDeleteSameMedias, error: ", e, "g_db.SearchHistoryMigrate", null);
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
        int b2 = r0d.b(2048, context);
        if (b2 > 0) {
            return 100 / (b2 + 1);
        }
        return 100;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return Uri.parse("content://com.oplus.gallery.database.provider.gallery/search_history");
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "suggestions.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z) {
        if (z) {
            return "select count(*) from suggestions";
        }
        return "select * from suggestions";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 2048;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.SearchHistoryMigrate";
    }
}
