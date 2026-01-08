package com.baidu.mshield.rp.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import com.baidu.mshield.ac.F;
import com.oplus.aiunit.vision.xn;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ReportDb.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f971a;
    public C0038a b;
    public SQLiteDatabase c;
    public Context d;

    public a(Context context) {
        this.d = context;
        this.b = new C0038a(this, context);
        com.baidu.mshield.sharedpreferences.a.a(context);
        d();
    }

    public long a(String str) {
        try {
            return this.c.insert("c", null, xn.a("b", str));
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1;
        }
    }

    public boolean b(String str) {
        boolean z = true;
        try {
            Cursor query = this.c.query("c", null, "b=?", new String[]{str}, null, null, null);
            if (query != null && query.getCount() > 0) {
                z = false;
            }
            if (query != null) {
                query.close();
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return z;
    }

    public List<com.baidu.mshield.rp.d.a> c() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = this.c.query("r", null, "i=5", null, null, null, "d desc", "100");
            if (query != null) {
                while (query.moveToNext()) {
                    com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                    aVar.f972a = query.getInt(query.getColumnIndex(com.baidu.mapauto.auth.net.a.b));
                    aVar.b = query.getString(query.getColumnIndex("b"));
                    aVar.c = query.getInt(query.getColumnIndex("c"));
                    aVar.e = query.getLong(query.getColumnIndex("d"));
                    aVar.f = query.getInt(query.getColumnIndex("g"));
                    aVar.g = query.getInt(query.getColumnIndex("e"));
                    aVar.h = query.getInt(query.getColumnIndex("f"));
                    aVar.i = query.getInt(query.getColumnIndex("i"));
                    aVar.j = query.getString(query.getColumnIndex("j"));
                    String string = query.getString(query.getColumnIndex("h"));
                    try {
                        string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes(UCHeaderHelperV2.UTF_8)));
                    } catch (Exception e) {
                        com.baidu.mshield.utility.a.a(e);
                    }
                    aVar.d = string;
                    arrayList.add(aVar);
                }
            }
            if (query != null) {
                query.close();
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return arrayList;
    }

    public final void d() {
        try {
            this.c = this.b.getWritableDatabase();
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public List<com.baidu.mshield.rp.d.a> b(int i) {
        String str;
        Cursor cursor;
        Throwable th;
        Cursor query;
        ArrayList arrayList = new ArrayList();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            com.baidu.mshield.sharedpreferences.a a2 = com.baidu.mshield.sharedpreferences.a.a(this.d);
            int F = a2.F() * 3600000;
            if (i == 2) {
                str = "(d <= (" + currentTimeMillis + "-e*3600000) or e=0 )";
            } else {
                str = "(d <= (" + currentTimeMillis + "-e*3600000) or e=0 ) and (g!=2 or d<=" + (currentTimeMillis - ((long) F)) + ")";
            }
            try {
                if (i == 2) {
                    query = this.c.query("r", null, str, null, null, null, "d desc", Integer.toString(100));
                } else {
                    query = this.c.query("r", null, str, null, null, null, "d desc", Integer.toString(a2.h()));
                }
                cursor = query;
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        try {
                            com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                            aVar.f972a = cursor.getInt(cursor.getColumnIndex(com.baidu.mapauto.auth.net.a.b));
                            aVar.b = cursor.getString(cursor.getColumnIndex("b"));
                            aVar.c = cursor.getInt(cursor.getColumnIndex("c"));
                            aVar.e = cursor.getLong(cursor.getColumnIndex("d"));
                            aVar.f = cursor.getInt(cursor.getColumnIndex("g"));
                            aVar.g = cursor.getInt(cursor.getColumnIndex("e"));
                            aVar.h = cursor.getInt(cursor.getColumnIndex("f"));
                            aVar.i = cursor.getInt(cursor.getColumnIndex("i"));
                            aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                            String string = cursor.getString(cursor.getColumnIndex("h"));
                            try {
                                string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes(UCHeaderHelperV2.UTF_8)));
                            } catch (Exception e) {
                                com.baidu.mshield.utility.a.a(e);
                            }
                            aVar.d = string;
                            arrayList.add(aVar);
                        } catch (Throwable th2) {
                            th = th2;
                            com.baidu.mshield.utility.a.a(th);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return arrayList;
                        }
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (Throwable th4) {
            com.baidu.mshield.utility.a.a(th4);
        }
        return arrayList;
    }

    public static synchronized a a(Context context) {
        a aVar;
        synchronized (a.class) {
            if (f971a == null) {
                f971a = new a(context);
            }
            aVar = f971a;
        }
        return aVar;
    }

    public long a(com.baidu.mshield.rp.d.a aVar) {
        String encodeToString;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", aVar.b);
            contentValues.put("c", Integer.valueOf(aVar.c));
            contentValues.put("d", Long.valueOf(aVar.e));
            contentValues.put("e", Integer.valueOf(aVar.g));
            contentValues.put("g", Integer.valueOf(aVar.f));
            contentValues.put("f", Integer.valueOf(aVar.h));
            contentValues.put("i", Integer.valueOf(aVar.i));
            contentValues.put("j", aVar.j);
            try {
                encodeToString = Base64.encodeToString(F.getInstance().ae(aVar.d.getBytes(), "xVOTuxgN3lkRN2v4".getBytes(UCHeaderHelperV2.UTF_8)), 0);
            } catch (Exception e) {
                com.baidu.mshield.utility.a.a(e);
            }
            contentValues.put("h", encodeToString);
            return this.c.insert("r", null, contentValues);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1;
        }
    }

    public int a(int i) {
        try {
            SQLiteDatabase sQLiteDatabase = this.c;
            return sQLiteDatabase.delete("r", "a=?", new String[]{i + ""});
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1;
        }
    }

    public int a(List<Integer> list) {
        int i = -1;
        try {
            this.c.beginTransaction();
            for (Integer num : list) {
                i = a(num.intValue());
                if (i <= 0) {
                    com.baidu.mshield.rp.f.a.f975a = System.currentTimeMillis();
                }
            }
            this.c.setTransactionSuccessful();
            try {
                this.c.endTransaction();
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
                com.baidu.mshield.rp.f.a.f975a = System.currentTimeMillis();
            }
        } catch (Throwable th2) {
            try {
                com.baidu.mshield.utility.a.a(th2);
                com.baidu.mshield.rp.f.a.f975a = System.currentTimeMillis();
                try {
                    this.c.endTransaction();
                } catch (Throwable th3) {
                    com.baidu.mshield.utility.a.a(th3);
                    com.baidu.mshield.rp.f.a.f975a = System.currentTimeMillis();
                }
            } catch (Throwable th4) {
                try {
                    this.c.endTransaction();
                } catch (Throwable th5) {
                    com.baidu.mshield.utility.a.a(th5);
                    com.baidu.mshield.rp.f.a.f975a = System.currentTimeMillis();
                }
                throw th4;
            }
        }
        return i;
    }

    public List<com.baidu.mshield.rp.d.a> a(boolean z, int i) {
        String str;
        Cursor cursor;
        Throwable th;
        Cursor query;
        ArrayList arrayList = new ArrayList();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (z) {
                str = "(d < (" + currentTimeMillis + "-f*3600000) and f!= 0)";
            } else {
                str = "d<=" + (currentTimeMillis - 259200000);
            }
            try {
                if (i == 2) {
                    query = this.c.query("r", null, str, null, null, null, "d desc", "100");
                } else {
                    int h = com.baidu.mshield.sharedpreferences.a.a(this.d).h();
                    com.baidu.mshield.b.c.a.b("sj-trigger report 3g limit" + Integer.toString(h));
                    query = this.c.query("r", null, str, null, null, null, "d desc", Integer.toString(h));
                }
                cursor = query;
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        try {
                            com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                            aVar.f972a = cursor.getInt(cursor.getColumnIndex(com.baidu.mapauto.auth.net.a.b));
                            aVar.b = cursor.getString(cursor.getColumnIndex("b"));
                            aVar.c = cursor.getInt(cursor.getColumnIndex("c"));
                            aVar.e = cursor.getLong(cursor.getColumnIndex("d"));
                            aVar.f = cursor.getInt(cursor.getColumnIndex("g"));
                            aVar.g = cursor.getInt(cursor.getColumnIndex("e"));
                            aVar.h = cursor.getInt(cursor.getColumnIndex("f"));
                            aVar.i = cursor.getInt(cursor.getColumnIndex("i"));
                            aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                            String string = cursor.getString(cursor.getColumnIndex("h"));
                            try {
                                string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes(UCHeaderHelperV2.UTF_8)));
                            } catch (Exception e) {
                                com.baidu.mshield.utility.a.a(e);
                            }
                            aVar.d = string;
                            arrayList.add(aVar);
                        } catch (Throwable th2) {
                            th = th2;
                            com.baidu.mshield.utility.a.a(th);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return arrayList;
                        }
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (Throwable th4) {
            com.baidu.mshield.utility.a.a(th4);
        }
        return arrayList;
    }

    public int b() {
        int i = 0;
        try {
            Cursor query = this.c.query("r", null, null, null, null, null, null, null);
            if (query != null) {
                i = query.getCount();
            }
            if (query != null) {
                query.close();
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return i;
    }

    public int a() {
        com.baidu.mshield.sharedpreferences.a a2 = com.baidu.mshield.sharedpreferences.a.a(this.d);
        long currentTimeMillis = System.currentTimeMillis();
        int I = a2.I() * 86400000;
        try {
            return this.c.delete("r", "(d <= ? or (d < (" + currentTimeMillis + "-f*3600000) and f!= 0)) and b != '1001001'and i != 5 ", new String[]{String.valueOf(currentTimeMillis - ((long) I))});
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1;
        }
    }

    /* compiled from: ReportDb.java */
    /* renamed from: com.baidu.mshield.rp.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0038a extends SQLiteOpenHelper {
        public C0038a(a aVar, Context context) {
            super(context, "msre.db", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            sQLiteDatabase.execSQL("create table if not exists c(a integer primary key autoincrement, b text); ");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }
}
