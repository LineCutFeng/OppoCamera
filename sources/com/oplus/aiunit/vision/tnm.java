package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* compiled from: TrackSQLiteHelper.java */
/* loaded from: classes11.dex */
public final class tnm extends SQLiteOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    public static volatile tnm f10438a;
    public static volatile SQLiteDatabase b;

    public tnm(Context context) {
        super(context, "track_crash_collector_db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0067 A[LOOP:1: B:29:0x0067->B:35:0x008a, LOOP_START, PHI: r2 
      PHI: (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:28:0x0065, B:35:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(android.database.sqlite.SQLiteDatabase r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "PRAGMA table_info("
            r1 = -1
            r2 = 0
            r3 = 0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Exception -> 0x0059, all -> 0x0051
            r4.<init>(r0)     // Catch: Exception -> 0x0059, all -> 0x0051
            r4.append(r7)     // Catch: Exception -> 0x0059, all -> 0x0051
            java.lang.String r7 = ")"
            r4.append(r7)     // Catch: Exception -> 0x0059, all -> 0x0051
            java.lang.String r7 = r4.toString()     // Catch: Exception -> 0x0059, all -> 0x0051
            android.database.Cursor r6 = r6.rawQuery(r7, r3)     // Catch: Exception -> 0x0059, all -> 0x0051
            if (r6 == 0) goto L_0x004b
            java.lang.String r7 = "name"
            int r7 = r6.getColumnIndex(r7)     // Catch: Exception -> 0x0047, all -> 0x0044
            if (r1 != r7) goto L_0x0028
            r6.close()     // Catch: Exception -> 0x0027
        L_0x0027:
            return r3
        L_0x0028:
            int r0 = r6.getCount()     // Catch: Exception -> 0x0047, all -> 0x0044
            java.lang.String[] r3 = new java.lang.String[r0]     // Catch: Exception -> 0x0047, all -> 0x0044
            r6.moveToFirst()     // Catch: Exception -> 0x0047, all -> 0x0044
            r0 = r2
        L_0x0032:
            boolean r4 = r6.isAfterLast()     // Catch: Exception -> 0x0047, all -> 0x0044
            if (r4 != 0) goto L_0x004b
            java.lang.String r4 = r6.getString(r7)     // Catch: Exception -> 0x0047, all -> 0x0044
            r3[r0] = r4     // Catch: Exception -> 0x0047, all -> 0x0044
            int r0 = r0 + 1
            r6.moveToNext()     // Catch: Exception -> 0x0047, all -> 0x0044
            goto L_0x0032
        L_0x0044:
            r7 = move-exception
            r3 = r6
            goto L_0x0053
        L_0x0047:
            r5 = r3
            r3 = r6
            r6 = r5
            goto L_0x005a
        L_0x004b:
            if (r6 == 0) goto L_0x0060
            r6.close()     // Catch: Exception -> 0x0060
            goto L_0x0060
        L_0x0051:
            r6 = move-exception
            r7 = r6
        L_0x0053:
            if (r3 == 0) goto L_0x0058
            r3.close()     // Catch: Exception -> 0x0058
        L_0x0058:
            throw r7
        L_0x0059:
            r6 = r3
        L_0x005a:
            if (r3 == 0) goto L_0x005f
            r3.close()     // Catch: Exception -> 0x005f
        L_0x005f:
            r3 = r6
        L_0x0060:
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            r6.<init>()
            if (r3 == 0) goto L_0x008d
        L_0x0067:
            int r7 = r3.length
            if (r2 >= r7) goto L_0x008d
            int r7 = r3.length
            int r7 = r7 + r1
            if (r2 != r7) goto L_0x0074
            r7 = r3[r2]
            r6.append(r7)
            goto L_0x008a
        L_0x0074:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r0 = r3[r2]
            r7.append(r0)
            java.lang.String r0 = ","
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.append(r7)
        L_0x008a:
            int r2 = r2 + 1
            goto L_0x0067
        L_0x008d:
            java.lang.String r6 = r6.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tnm.a(android.database.sqlite.SQLiteDatabase, java.lang.String):java.lang.String");
    }

    public static SQLiteDatabase c() {
        if (f10438a == null) {
            synchronized (tnm.class) {
                if (f10438a == null) {
                    f10438a = new tnm(xzb.f12334a);
                }
            }
        }
        if (b == null || !b.isOpen()) {
            synchronized (tnm.class) {
                if (b == null || !b.isOpen()) {
                    b = f10438a.getWritableDatabase();
                }
            }
        }
        return b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0036, code lost:
        if (r2 != null) goto L_0x0038;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean k(android.database.sqlite.SQLiteDatabase r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "select count(*) as c from sqlite_master where type ='table' and name ='"
            r1 = 0
            if (r5 != 0) goto L_0x0006
            return r1
        L_0x0006:
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Exception -> 0x0036, all -> 0x002f
            r3.<init>(r0)     // Catch: Exception -> 0x0036, all -> 0x002f
            java.lang.String r5 = r5.trim()     // Catch: Exception -> 0x0036, all -> 0x002f
            r3.append(r5)     // Catch: Exception -> 0x0036, all -> 0x002f
            java.lang.String r5 = "' "
            r3.append(r5)     // Catch: Exception -> 0x0036, all -> 0x002f
            java.lang.String r5 = r3.toString()     // Catch: Exception -> 0x0036, all -> 0x002f
            android.database.Cursor r2 = r4.rawQuery(r5, r2)     // Catch: Exception -> 0x0036, all -> 0x002f
            boolean r4 = r2.moveToNext()     // Catch: Exception -> 0x0036, all -> 0x002f
            if (r4 == 0) goto L_0x0038
            int r4 = r2.getInt(r1)     // Catch: Exception -> 0x0036, all -> 0x002f
            if (r4 <= 0) goto L_0x0038
            r4 = 1
            r1 = r4
            goto L_0x0038
        L_0x002f:
            r4 = move-exception
            if (r2 == 0) goto L_0x0035
            r2.close()     // Catch: Exception -> 0x0035
        L_0x0035:
            throw r4
        L_0x0036:
            if (r2 == 0) goto L_0x003b
        L_0x0038:
            r2.close()     // Catch: Exception -> 0x003b
        L_0x003b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tnm.k(android.database.sqlite.SQLiteDatabase, java.lang.String):boolean");
    }

    public static void m(SQLiteDatabase sQLiteDatabase, String[] strArr) {
        try {
            try {
            } catch (Exception unused) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + strArr[i]);
                    } catch (Exception unused2) {
                    }
                }
                sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
            }
            if (strArr.length == 0) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception unused3) {
                }
            } else {
                sQLiteDatabase.beginTransaction();
                for (String str : strArr) {
                    if (k(sQLiteDatabase, str)) {
                        sQLiteDatabase.execSQL("ALTER TABLE " + str + " RENAME TO " + (str + "_temp"));
                    }
                }
                sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
                for (String str2 : strArr) {
                    String str3 = str2 + "_temp";
                    if (k(sQLiteDatabase, str3)) {
                        String a2 = a(sQLiteDatabase, str3);
                        try {
                            sQLiteDatabase.execSQL("INSERT INTO " + str2 + " (" + a2 + ")  SELECT " + a2 + " FROM " + str3);
                        } catch (Exception unused4) {
                        }
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str3);
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception unused5) {
                }
            }
        } catch (Throwable th) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Exception unused6) {
            }
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        m(sQLiteDatabase, new String[]{"table_exception_cache"});
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        m(sQLiteDatabase, new String[]{"table_exception_cache"});
    }
}
