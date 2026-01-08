package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.google.common.net.HttpHeaders;
import java.util.regex.Pattern;

/* compiled from: ScanFaceMigrate.java */
/* loaded from: classes9.dex */
public final class cej extends yr1 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;
    public static final int J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int O;
    public static final int P;
    public static final String[] b = {"_id", "_data", "media_type", "invalid", "is_recycled", "no_face", "thumb_width", "thumb_height", "group_id", "group_name", "group_visible", "has_big_face", "feature", "score", "yaw", "pitch", "roll", "eye_dist", "age", "sex", "race", "skin", "luminance", "rect_left", "rect_top", "rect_right", "rect_bottom", "best_score", "is_chosen", "is_default_cover", "is_small_face", "is_single_face", "face_scan_date", "group_date", "is_manual", "manual_date", "model_version", "is_group_on_cloud", "face_visible", "face_removable", "handle_state"};
    public static final int c = 1;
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
    public static final int t;
    public static final int u;
    public static final int v;
    public static final int w;
    public static final int x;
    public static final int y;
    public static final int z;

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
        int i17 = i16 + 1;
        s = i17;
        int i18 = i17 + 1;
        t = i18;
        int i19 = i18 + 1;
        u = i19;
        int i20 = i19 + 1;
        v = i20;
        int i21 = i20 + 1;
        w = i21;
        int i22 = i21 + 1;
        x = i22;
        int i23 = i22 + 1;
        y = i23;
        int i24 = i23 + 1;
        z = i24;
        int i25 = i24 + 1;
        A = i25;
        int i26 = i25 + 1;
        B = i26;
        int i27 = i26 + 1;
        C = i27;
        int i28 = i27 + 1;
        D = i28;
        int i29 = i28 + 1;
        E = i29;
        int i30 = i29 + 1;
        F = i30;
        int i31 = i30 + 1;
        G = i31;
        int i32 = i31 + 1;
        H = i32;
        int i33 = i32 + 1;
        I = i33;
        int i34 = i33 + 1;
        J = i34;
        int i35 = i34 + 1;
        K = i35;
        int i36 = i35 + 1;
        L = i36;
        int i37 = i36 + 1;
        M = i37;
        int i38 = i37 + 1;
        N = i38;
        int i39 = i38 + 1;
        O = i39;
        P = i39 + 1;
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
        zr2.b(cursor, str5, contentValues, str5);
        String str6 = strArr[i];
        zr2.b(cursor, str6, contentValues, str6);
        String str7 = strArr[j];
        zr2.b(cursor, str7, contentValues, str7);
        contentValues.put(strArr[k], cursor.getString(cursor.getColumnIndex("name")));
        zr2.b(cursor, "show_state", contentValues, strArr[l]);
        String str8 = strArr[m];
        zr2.b(cursor, str8, contentValues, str8);
        String str9 = strArr[n];
        contentValues.put(str9, cursor.getBlob(cursor.getColumnIndex(str9)));
        String str10 = strArr[o];
        contentValues.put(str10, Float.valueOf(cursor.getFloat(cursor.getColumnIndex(str10))));
        String str11 = strArr[p];
        contentValues.put(str11, Float.valueOf(cursor.getFloat(cursor.getColumnIndex(str11))));
        String str12 = strArr[q];
        contentValues.put(str12, Float.valueOf(cursor.getFloat(cursor.getColumnIndex(str12))));
        String str13 = strArr[r];
        contentValues.put(str13, Float.valueOf(cursor.getFloat(cursor.getColumnIndex(str13))));
        String str14 = strArr[s];
        contentValues.put(str14, Float.valueOf(cursor.getFloat(cursor.getColumnIndex(str14))));
        int i5 = t;
        int i6 = cursor.getInt(cursor.getColumnIndex(strArr[i5]));
        if (i6 > 0) {
            contentValues.put(strArr[i5], Integer.valueOf(i6));
        }
        String str15 = strArr[u];
        zr2.b(cursor, str15, contentValues, str15);
        String str16 = strArr[v];
        zr2.b(cursor, str16, contentValues, str16);
        String str17 = strArr[w];
        zr2.b(cursor, str17, contentValues, str17);
        String str18 = strArr[x];
        zr2.b(cursor, str18, contentValues, str18);
        String str19 = strArr[y];
        zr2.b(cursor, str19, contentValues, str19);
        String str20 = strArr[z];
        zr2.b(cursor, str20, contentValues, str20);
        String str21 = strArr[A];
        zr2.b(cursor, str21, contentValues, str21);
        String str22 = strArr[B];
        zr2.b(cursor, str22, contentValues, str22);
        String str23 = strArr[C];
        zr2.b(cursor, str23, contentValues, str23);
        String str24 = strArr[D];
        zr2.b(cursor, str24, contentValues, str24);
        String str25 = strArr[E];
        zr2.b(cursor, str25, contentValues, str25);
        String str26 = strArr[F];
        zr2.b(cursor, str26, contentValues, str26);
        String str27 = strArr[G];
        zr2.b(cursor, str27, contentValues, str27);
        String str28 = strArr[H];
        contentValues.put(str28, Long.valueOf(cursor.getLong(cursor.getColumnIndex(str28))));
        String str29 = strArr[I];
        contentValues.put(str29, Long.valueOf(cursor.getLong(cursor.getColumnIndex(str29))));
        String str30 = strArr[J];
        zr2.b(cursor, str30, contentValues, str30);
        String str31 = strArr[K];
        zr2.b(cursor, str31, contentValues, str31);
        String str32 = strArr[L];
        zr2.b(cursor, str32, contentValues, str32);
        String str33 = strArr[M];
        zr2.b(cursor, str33, contentValues, str33);
        String str34 = strArr[N];
        zr2.b(cursor, str34, contentValues, str34);
        String str35 = strArr[O];
        zr2.b(cursor, str35, contentValues, str35);
        String str36 = strArr[P];
        zr2.b(cursor, str36, contentValues, str36);
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int d(Context context, SQLiteDatabase sQLiteDatabase) {
        Cursor query;
        String[] strArr = b;
        try {
            query = context.getContentResolver().query(ot8.a(), new String[]{strArr[0]}, null, null, null);
        } catch (Exception e2) {
            mq1.b("compareAndDeleteSameMedias, error: ", e2, "g_db.ScanFaceMigrate", null);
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
        int delete = sQLiteDatabase.delete("facescluster", sb.toString(), null);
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
        return sQLiteDatabase.delete("facescluster", sb.toString(), null);
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final Uri g() {
        return ot8.a();
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String h() {
        return "tags.db";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String i(boolean z2) {
        if (z2) {
            return "select count(*) from facescluster";
        }
        return "select * from facescluster";
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final int j() {
        return 256;
    }

    @Override // com.oplus.aiunit.vision.yr1
    public final String k() {
        return "g_db.ScanFaceMigrate";
    }
}
