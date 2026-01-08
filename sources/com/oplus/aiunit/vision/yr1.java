package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import java.util.ArrayList;

/* compiled from: BaseMigrate.java */
/* loaded from: classes9.dex */
public abstract class yr1 {

    /* renamed from: a  reason: collision with root package name */
    public int f12678a = 0;

    public abstract ContentValues a(Cursor cursor);

    public final ArrayList<ContentValues> b(Cursor cursor) {
        ArrayList<ContentValues> arrayList = new ArrayList<>();
        if (cursor != null && cursor.getCount() > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            while (cursor.moveToNext()) {
                arrayList.add(a(cursor));
            }
            String k = k();
            kg8.d(k, "build time: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        return arrayList;
    }

    public boolean c(Context context) {
        if (n(context) > 0) {
            return true;
        }
        return false;
    }

    public abstract int d(Context context, SQLiteDatabase sQLiteDatabase);

    public abstract int e(Context context, SQLiteDatabase sQLiteDatabase, ContentValues[] contentValuesArr);

    public int f(Context context) {
        int b = r0d.b(j(), context);
        if (b > 0) {
            return 999 / (b + 1);
        }
        return 999;
    }

    public abstract Uri g();

    public abstract String h();

    public abstract String i(boolean z);

    public abstract int j();

    public abstract String k();

    public int l(Context context, SQLiteDatabase sQLiteDatabase, ArrayList<ContentValues> arrayList) {
        Exception e;
        long currentTimeMillis;
        int bulkInsert;
        ContentValues[] contentValuesArr = null;
        int i = 0;
        if (arrayList.isEmpty()) {
            kg8.K(k(), "insertOrUpdate, database is null or toValues is empty.", null);
            return 0;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        ContentResolver contentResolver = context.getContentResolver();
        Throwable th = null;
        while (!arrayList.isEmpty()) {
            try {
                currentTimeMillis = System.currentTimeMillis();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                contentValuesArr = m65.N(f(context), arrayList);
                bulkInsert = contentResolver.bulkInsert(g(), contentValuesArr);
                kg8.e(k(), "insertOrUpdate, insertCount: " + bulkInsert + ", time: " + (System.currentTimeMillis() - currentTimeMillis), th);
            } catch (Exception e3) {
                e = e3;
                if (r0d.e(j(), context) >= 3 && contentValuesArr != null) {
                    e(context, sQLiteDatabase, contentValuesArr);
                    r0d.c(j(), context);
                }
                kg8.o(k(), "insertOrUpdate, error: ", e);
                th = null;
            }
            if (bulkInsert > 0) {
                long currentTimeMillis3 = System.currentTimeMillis();
                int e4 = e(context, sQLiteDatabase, contentValuesArr);
                kg8.e(k(), "insertOrUpdate, delTime: " + (System.currentTimeMillis() - currentTimeMillis3) + ", insertCount: " + bulkInsert + ", deleteCount: " + e4 + ", batchCount: " + f(context), null);
                i += bulkInsert;
                r0d.c(j(), context);
                th = null;
            }
        }
        if (i > 0) {
            context.getContentResolver().notifyChange(g(), null);
        }
        xn.c(currentTimeMillis2, be8.a("insertOrUpdate, migrateCnt: ", i, ", migrate time: "), k(), null);
        return i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v1, resolved type: java.io.Closeable[] */
    /* JADX DEBUG: Multi-variable search result rejected for r14v5, resolved type: java.io.Closeable[] */
    /* JADX WARN: Multi-variable type inference failed */
    public int m(Context context) {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        Exception e;
        try {
            kg8.d(k(), "migrateTo, start");
            Object obj = null;
            try {
                sQLiteDatabase = m65.O(context, h());
                try {
                    if (sQLiteDatabase == null) {
                        kg8.I(k(), "migrateTo, database is null, no need to migrate. db: " + h());
                        yfa.c(null, sQLiteDatabase);
                        return 0;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    int d = d(context, sQLiteDatabase);
                    kg8.n(k(), "migrateTo compare and delete same, delCount: " + d + ", time: " + (System.currentTimeMillis() - currentTimeMillis));
                    Cursor o = o(sQLiteDatabase, false);
                    try {
                        String k = k();
                        StringBuilder sb = new StringBuilder("migrateTo, need migrate count: ");
                        if (o != null) {
                            obj = Integer.valueOf(o.getCount());
                        }
                        sb.append(obj);
                        sb.append(", query time: ");
                        sb.append(System.currentTimeMillis() - currentTimeMillis);
                        kg8.d(k, sb.toString());
                        int l = l(context, sQLiteDatabase, b(o));
                        yfa.c(o, sQLiteDatabase);
                        return l;
                    } catch (Exception e2) {
                        e = e2;
                        obj = o;
                        kg8.I(this.k(), "migrateTo, error:" + e);
                        yfa.c(obj, sQLiteDatabase);
                        return 0;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = o;
                        yfa.c(obj, sQLiteDatabase);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
                sQLiteDatabase = null;
            } catch (Throwable th3) {
                th = th3;
                sQLiteDatabase = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: java.io.Closeable[] */
    /* JADX WARN: Multi-variable type inference failed */
    public int n(Context context) {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        Exception e;
        int i;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            sQLiteDatabase = m65.O(context, h());
            try {
                if (sQLiteDatabase == null) {
                    kg8.I(k(), "needMigrateCount, database is null, no need to migrate. db: " + h());
                    yfa.c(null, sQLiteDatabase);
                    return 0;
                }
                Cursor o = o(sQLiteDatabase, true);
                if (o != null) {
                    o.moveToFirst();
                    i = o.getInt(0);
                } else {
                    i = 0;
                }
                yfa.c(o, sQLiteDatabase);
                return i;
            } catch (Exception e2) {
                e = e2;
                kg8.n(k(), "needMigrateCount, error: " + e);
                yfa.c(null, sQLiteDatabase);
                return 0;
            }
        } catch (Exception e3) {
            e = e3;
            sQLiteDatabase = null;
        } catch (Throwable th3) {
            th = th3;
            context = null;
            yfa.c(0, context);
            throw th;
        }
    }

    public Cursor o(SQLiteDatabase sQLiteDatabase, boolean z) {
        try {
            return sQLiteDatabase.rawQuery(i(z), null);
        } catch (Exception e) {
            mq1.b("queryOldTable, error: ", e, k(), null);
            return null;
        }
    }
}
