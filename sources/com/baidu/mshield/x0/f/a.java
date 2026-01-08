package com.baidu.mshield.x0.f;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.baidu.mshield.x0.d.d;
import com.oplus.aiunit.vision.vdo;

/* compiled from: VolcanoDb.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f1003a;
    public C0041a d;
    public SQLiteDatabase e;
    public String b = "msvolcano.db";
    public int c = 1;
    public String f = "msal";
    public String g = vdo.a(new StringBuilder("CREATE TABLE IF NOT EXISTS "), this.f, "(a TEXT PRIMARY KEY ON CONFLICT ABORT,b INTEGER,c TEXT)");

    public a(Context context) {
        try {
            context.getApplicationContext();
            C0041a aVar = new C0041a(context.getApplicationContext());
            this.d = aVar;
            this.e = aVar.getWritableDatabase();
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static synchronized a a(Context context) {
        a aVar;
        synchronized (a.class) {
            if (f1003a == null) {
                f1003a = new a(context);
            }
            aVar = f1003a;
        }
        return aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0027, code lost:
        if (r9.isClosed() == false) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0034, code lost:
        if (r9.isClosed() == false) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0036, code lost:
        r9.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(java.lang.String r11) {
        /*
            r10 = this;
            android.database.sqlite.SQLiteDatabase r0 = r10.e
            r8 = 0
            if (r0 != 0) goto L_0x0006
            return r8
        L_0x0006:
            r9 = 0
            java.lang.String r1 = r10.f     // Catch: all -> 0x002a
            r2 = 0
            java.lang.String r3 = "a=?"
            java.lang.String[] r4 = new java.lang.String[]{r11}     // Catch: all -> 0x002a
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r9 = r0.query(r1, r2, r3, r4, r5, r6, r7)     // Catch: all -> 0x002a
            if (r9 == 0) goto L_0x0021
            int r10 = r9.getCount()     // Catch: all -> 0x002a
            if (r10 <= 0) goto L_0x0021
            r10 = 1
            r8 = r10
        L_0x0021:
            if (r9 == 0) goto L_0x0039
            boolean r10 = r9.isClosed()
            if (r10 != 0) goto L_0x0039
            goto L_0x0036
        L_0x002a:
            r10 = move-exception
            com.baidu.mshield.x0.d.d.a(r10)     // Catch: all -> 0x003a
            if (r9 == 0) goto L_0x0039
            boolean r10 = r9.isClosed()
            if (r10 != 0) goto L_0x0039
        L_0x0036:
            r9.close()
        L_0x0039:
            return r8
        L_0x003a:
            r10 = move-exception
            if (r9 == 0) goto L_0x0046
            boolean r11 = r9.isClosed()
            if (r11 != 0) goto L_0x0046
            r9.close()
        L_0x0046:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.f.a.b(java.lang.String):boolean");
    }

    public int a(com.baidu.mshield.x0.d.a aVar) {
        if (aVar == null || this.e == null) {
            return 0;
        }
        try {
            String b = d.b(aVar.f992a);
            if (TextUtils.isEmpty(b)) {
                return 0;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(com.baidu.mapauto.auth.net.a.b, b);
            contentValues.put("b", Integer.valueOf(aVar.b));
            contentValues.put("c", Long.valueOf(aVar.c));
            if (b(b)) {
                return this.e.update(this.f, contentValues, "a= ?", new String[]{b});
            }
            return (int) this.e.insert(this.f, null, contentValues);
        } catch (Throwable th) {
            while (true) {
                d.a(th);
                return 0;
            }
        }
    }

    public com.baidu.mshield.x0.d.a a(String str) {
        com.baidu.mshield.x0.d.a aVar;
        Cursor cursor;
        Throwable th;
        String b;
        boolean isClosed;
        com.baidu.mshield.x0.d.a aVar2 = null;
        if (this.e == null) {
            return null;
        }
        try {
            b = d.b(str);
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        cursor = this.e.query(this.f, null, "a=?", new String[]{b}, null, null, null);
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    while (cursor.moveToNext()) {
                        aVar = new com.baidu.mshield.x0.d.a();
                        try {
                            aVar.f992a = d.a(cursor.getString(cursor.getColumnIndex(com.baidu.mapauto.auth.net.a.b)));
                            aVar.b = cursor.getInt(cursor.getColumnIndex("b"));
                            aVar.c = Long.parseLong(cursor.getString(cursor.getColumnIndex("c")));
                            aVar2 = aVar;
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                d.a(th);
                                if (cursor != null || cursor.isClosed()) {
                                    return aVar;
                                }
                                aVar2 = aVar;
                                return aVar2;
                            } finally {
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                aVar = aVar2;
                d.a(th);
                if (cursor != null) {
                }
                return aVar;
            }
        }
        if (cursor == null || isClosed) {
            return aVar2;
        }
        return aVar2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0063, code lost:
        if (r1.isClosed() == false) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0070, code lost:
        if (r1.isClosed() == false) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0072, code lost:
        r1.close();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.baidu.mshield.x0.d.a> a() {
        /*
            r10 = this;
            android.database.sqlite.SQLiteDatabase r0 = r10.e
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r2 = r10.e     // Catch: all -> 0x0066
            java.lang.String r3 = r10.f     // Catch: all -> 0x0066
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r9 = "b DESC"
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x0066
            if (r1 == 0) goto L_0x005d
            int r10 = r1.getCount()     // Catch: all -> 0x0066
            if (r10 <= 0) goto L_0x005d
        L_0x0022:
            boolean r10 = r1.moveToNext()     // Catch: all -> 0x0066
            if (r10 == 0) goto L_0x005d
            com.baidu.mshield.x0.d.a r10 = new com.baidu.mshield.x0.d.a     // Catch: all -> 0x0066
            r10.<init>()     // Catch: all -> 0x0066
            java.lang.String r2 = "a"
            int r2 = r1.getColumnIndex(r2)     // Catch: all -> 0x0066
            java.lang.String r2 = r1.getString(r2)     // Catch: all -> 0x0066
            java.lang.String r2 = com.baidu.mshield.x0.d.d.a(r2)     // Catch: all -> 0x0066
            r10.f992a = r2     // Catch: all -> 0x0066
            java.lang.String r2 = "b"
            int r2 = r1.getColumnIndex(r2)     // Catch: all -> 0x0066
            int r2 = r1.getInt(r2)     // Catch: all -> 0x0066
            r10.b = r2     // Catch: all -> 0x0066
            java.lang.String r2 = "c"
            int r2 = r1.getColumnIndex(r2)     // Catch: all -> 0x0066
            java.lang.String r2 = r1.getString(r2)     // Catch: all -> 0x0066
            long r2 = java.lang.Long.parseLong(r2)     // Catch: all -> 0x0066
            r10.c = r2     // Catch: all -> 0x0066
            r0.add(r10)     // Catch: all -> 0x0066
            goto L_0x0022
        L_0x005d:
            if (r1 == 0) goto L_0x0075
            boolean r10 = r1.isClosed()
            if (r10 != 0) goto L_0x0075
            goto L_0x0072
        L_0x0066:
            r10 = move-exception
            com.baidu.mshield.x0.d.d.a(r10)     // Catch: all -> 0x0076
            if (r1 == 0) goto L_0x0075
            boolean r10 = r1.isClosed()
            if (r10 != 0) goto L_0x0075
        L_0x0072:
            r1.close()
        L_0x0075:
            return r0
        L_0x0076:
            r10 = move-exception
            if (r1 == 0) goto L_0x0082
            boolean r0 = r1.isClosed()
            if (r0 != 0) goto L_0x0082
            r1.close()
        L_0x0082:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.f.a.a():java.util.List");
    }

    /* compiled from: VolcanoDb.java */
    /* renamed from: com.baidu.mshield.x0.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0041a extends SQLiteOpenHelper {
        public C0041a(Context context) {
            super(context, a.this.b, (SQLiteDatabase.CursorFactory) null, a.this.c);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(a.this.g);
            } catch (Throwable th) {
                d.a(th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }
}
