package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import android.util.LruCache;
import com.oplus.aiunit.vision.tb7;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Future;

/* compiled from: DownloadCache.java */
/* loaded from: classes9.dex */
public final class ps5 {
    public static final String j;
    public static final String l;
    public static final String[] m;
    public static ps5 n;
    public final tt7 c;
    public final SQLiteDatabase d;
    public static final String h = ts5.f10489a.f10273a;
    public static final String[] i = {"_id", "_data"};
    public static final String[] k = {"_id", "_data", "content_url", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE};

    /* renamed from: a  reason: collision with root package name */
    public final LruCache<String, c> f8664a = new LruCache<>(4);
    public final HashMap<String, b> b = new HashMap<>();
    public long f = 0;
    public boolean g = false;
    public final long e = 67108864;

    /* compiled from: DownloadCache.java */
    /* loaded from: classes9.dex */
    public final class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, "download.db", (SQLiteDatabase.CursorFactory) null, 2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            tb7 tb7 = ts5.f10489a;
            StringBuilder sb = new StringBuilder("CREATE TABLE ");
            String str = tb7.f10273a;
            sb.append(str);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT");
            StringBuilder sb2 = new StringBuilder();
            tb7.a[] aVarArr = tb7.b;
            for (tb7.a aVar : aVarArr) {
                if (!"_id".equals(aVar.f10274a)) {
                    sb.append(FileHighlighter.PARAMS_DIVIDER);
                    String str2 = aVar.f10274a;
                    sb.append(str2);
                    sb.append(' ');
                    sb.append(tb7.d[aVar.b]);
                    String str3 = aVar.f;
                    if (!TextUtils.isEmpty(str3)) {
                        sb.append(" DEFAULT ");
                        sb.append(str3);
                    }
                    if (aVar.d) {
                        if (sb2.length() == 0) {
                            sb2.append(str2);
                        } else {
                            sb2.append(FileHighlighter.PARAMS_DIVIDER);
                            sb2.append(str2);
                        }
                    }
                }
            }
            if (sb2.length() > 0) {
                sb.append(",UNIQUE(");
                sb.append((CharSequence) sb2);
                sb.append(')');
            }
            sb.append(");");
            sQLiteDatabase.execSQL(sb.toString());
            sb.setLength(0);
            for (tb7.a aVar2 : aVarArr) {
                if (aVar2.c) {
                    mu4.c(sb, "CREATE INDEX ", str, "_index_");
                    String str4 = aVar2.f10274a;
                    ydo.a(sb, str4, " ON ", str, " (");
                    sb.append(str4);
                    sb.append(");");
                    sQLiteDatabase.execSQL(sb.toString());
                    sb.setLength(0);
                }
            }
            if (tb7.c) {
                String str5 = str + "_fulltext";
                sb.append("CREATE VIRTUAL TABLE ");
                sb.append(str5);
                sb.append(" USING FTS3 (_id INTEGER PRIMARY KEY");
                for (tb7.a aVar3 : aVarArr) {
                    if (aVar3.e) {
                        sb.append(FileHighlighter.PARAMS_DIVIDER);
                        sb.append(aVar3.f10274a);
                        sb.append(" TEXT");
                    }
                }
                sb.append(");");
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                StringBuilder sb3 = new StringBuilder("INSERT OR REPLACE INTO ");
                sb3.append(str5);
                sb3.append(" (_id");
                for (tb7.a aVar4 : aVarArr) {
                    if (aVar4.e) {
                        sb3.append(FileHighlighter.PARAMS_DIVIDER);
                        sb3.append(aVar4.f10274a);
                    }
                }
                sb3.append(") VALUES (new._id");
                for (tb7.a aVar5 : aVarArr) {
                    if (aVar5.e) {
                        sb3.append(",new.");
                        sb3.append(aVar5.f10274a);
                    }
                }
                sb3.append(");");
                String sb4 = sb3.toString();
                sb.append("CREATE TRIGGER ");
                sb.append(str);
                ydo.a(sb, "_insert_trigger AFTER INSERT ON ", str, " FOR EACH ROW BEGIN ", sb4);
                sb.append("END;");
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                sb.append("CREATE TRIGGER ");
                ydo.a(sb, str, "_update_trigger AFTER UPDATE ON ", str, " FOR EACH ROW BEGIN ");
                sb.append(sb4);
                sb.append("END;");
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
                ydo.a(sb, "CREATE TRIGGER ", str, "_delete_trigger AFTER DELETE ON ", str);
                sb.append(" FOR EACH ROW BEGIN DELETE FROM ");
                sb.append(str5);
                sb.append(" WHERE _id = old._id; END;");
                sQLiteDatabase.execSQL(sb.toString());
                sb.setLength(0);
            }
            tt7[] u = ps5.this.c.u();
            if (u != null) {
                for (tt7 tt7 : u) {
                    if (!tt7.d()) {
                        kg8.n("DownloadCache", "onCreate, fail to remove");
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            tb7 tb7 = ts5.f10489a;
            StringBuilder sb = new StringBuilder("DROP TABLE IF EXISTS ");
            String str = tb7.f10273a;
            sb.append(str);
            sb.append(';');
            sQLiteDatabase.execSQL(sb.toString());
            sb.setLength(0);
            if (tb7.c) {
                sb.append("DROP TABLE IF EXISTS ");
                sb.append(str);
                sb.append("_fulltext");
                sb.append(';');
                sQLiteDatabase.execSQL(sb.toString());
            }
            onCreate(sQLiteDatabase);
        }
    }

    /* compiled from: DownloadCache.java */
    /* loaded from: classes9.dex */
    public class b implements ecb<tt7>, wd8<tt7> {

        /* renamed from: a  reason: collision with root package name */
        public final String f8666a;
        public final HashSet<d> b = new HashSet<>();
        public Future<tt7> c;

        public b(String str) {
            this.f8666a = str;
        }

        @Override // com.oplus.aiunit.vision.wd8
        public final void a(Future<tt7> future) {
            tt7 tt7;
            long j;
            c cVar = null;
            try {
                tt7 = future.get();
            } catch (Exception e) {
                kg8.o("DownloadCache", "onFutureDone: ", e);
                tt7 = null;
            }
            if (tt7 != null) {
                ps5 ps5 = ps5.this;
                String str = this.f8666a;
                String str2 = ps5.h;
                synchronized (ps5) {
                    long t = tt7.t();
                    ps5.f += t;
                    ContentValues contentValues = new ContentValues();
                    String valueOf = String.valueOf(xw4.c(str));
                    contentValues.put("_data", tt7.f());
                    contentValues.put("hash_code", valueOf);
                    contentValues.put("content_url", str);
                    contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(t));
                    contentValues.put("last_updated", Long.valueOf(System.currentTimeMillis()));
                    j = ps5.d.insert(ps5.h, "", contentValues);
                }
            } else {
                j = 0;
            }
            if (!future.isCancelled()) {
                synchronized (ps5.this.b) {
                    synchronized (ps5.this.f8664a) {
                        if (tt7 != null) {
                            cVar = new c(j, tt7);
                            ps5.this.f8664a.put(this.f8666a, cVar);
                        }
                    }
                    Iterator<d> it = this.b.iterator();
                    while (it.hasNext()) {
                        d next = it.next();
                        synchronized (next) {
                            if (!next.b) {
                                next.c = cVar;
                                next.notifyAll();
                            }
                        }
                    }
                    ps5.this.b.remove(this.f8666a);
                    ps5.this.d();
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x001a */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0032 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0030 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v18 */
        /* JADX WARN: Type inference failed for: r5v19 */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0047  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0058  */
        /* JADX WARNING: Removed duplicated region for block: B:42:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // com.oplus.aiunit.vision.ecb
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.tt7 e(com.oplus.aiunit.vision.fcb r6) {
            /*
                r5 = this;
                com.oplus.aiunit.vision.ps5 r6 = com.oplus.aiunit.vision.ps5.this
                java.lang.String r0 = "DownloadCache"
                r1 = 0
                java.net.URL r2 = new java.net.URL     // Catch: Exception -> 0x004f
                java.lang.String r5 = r5.f8666a     // Catch: Exception -> 0x004f
                r2.<init>(r5)     // Catch: Exception -> 0x004f
                java.lang.String r5 = "cache"
                java.lang.String r3 = ".tmp"
                com.oplus.aiunit.vision.tt7 r6 = r6.c     // Catch: Exception -> 0x004f
                com.oplus.aiunit.vision.tt7 r4 = new com.oplus.aiunit.vision.tt7     // Catch: Exception -> 0x004f
                if (r6 != 0) goto L_0x0018
                r6 = r1
                goto L_0x001a
            L_0x0018:
                java.io.File r6 = r6.b     // Catch: Exception -> 0x004f
            L_0x001a:
                java.io.File r5 = java.io.File.createTempFile(r5, r3, r6)     // Catch: Exception -> 0x004f
                r4.<init>(r5)     // Catch: Exception -> 0x004f
                java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: FileNotFoundException -> 0x0038, all -> 0x0034
                java.io.File r6 = r4.b     // Catch: FileNotFoundException -> 0x0038, all -> 0x0034
                r5.<init>(r6)     // Catch: FileNotFoundException -> 0x0038, all -> 0x0034
                boolean r6 = com.oplus.aiunit.vision.ps5.b(r2, r5)     // Catch: FileNotFoundException -> 0x0032, all -> 0x0030
                com.oplus.aiunit.vision.yfa.a(r5)     // Catch: Exception -> 0x004d
                goto L_0x0045
            L_0x0030:
                r6 = move-exception
                goto L_0x0049
            L_0x0032:
                r6 = move-exception
                goto L_0x003b
            L_0x0034:
                r5 = move-exception
                r6 = r5
                r5 = r1
                goto L_0x0049
            L_0x0038:
                r5 = move-exception
                r6 = r5
                r5 = r1
            L_0x003b:
                java.lang.String r2 = "requestDownload, e:"
                com.oplus.aiunit.vision.kg8.o(r0, r2, r6)     // Catch: all -> 0x0030
                com.oplus.aiunit.vision.yfa.a(r5)     // Catch: Exception -> 0x004d
                r6 = 0
            L_0x0045:
                if (r6 == 0) goto L_0x0056
                r1 = r4
                goto L_0x0064
            L_0x0049:
                com.oplus.aiunit.vision.yfa.a(r5)     // Catch: Exception -> 0x004d
                throw r6     // Catch: Exception -> 0x004d
            L_0x004d:
                r5 = move-exception
                goto L_0x0051
            L_0x004f:
                r5 = move-exception
                r4 = r1
            L_0x0051:
                java.lang.String r6 = "fail to download"
                com.oplus.aiunit.vision.kg8.o(r0, r6, r5)
            L_0x0056:
                if (r4 == 0) goto L_0x0064
                boolean r5 = r4.d()
                if (r5 != 0) goto L_0x0064
                java.lang.String r5 = "run, temp file  failed."
                com.oplus.aiunit.vision.kg8.o(r0, r5, r1)
            L_0x0064:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ps5.b.e(com.oplus.aiunit.vision.fcb):java.lang.Object");
        }
    }

    /* compiled from: DownloadCache.java */
    /* loaded from: classes9.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final tt7 f8667a;
        public final long b;

        public c(long j, tt7 tt7) {
            this.b = j;
            this.f8667a = tt7;
        }
    }

    /* compiled from: DownloadCache.java */
    /* loaded from: classes9.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public b f8668a;
        public boolean b = false;
        public c c;
    }

    static {
        Locale locale = Locale.ENGLISH;
        j = String.format(locale, "%s = ? AND %s = ?", "hash_code", "content_url");
        l = String.format(locale, "%s ASC", "last_access");
        m = new String[]{String.format(locale, "sum(%s)", GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE)};
    }

    public ps5(Context context, tt7 tt7) {
        this.c = tt7;
        this.d = new a(context).getWritableDatabase();
    }

    public static boolean b(URL url, FileOutputStream fileOutputStream) {
        InputStream inputStream;
        try {
            inputStream = null;
            try {
                inputStream = url.openStream();
                byte[] bArr = new byte[4096];
                for (int read = inputStream.read(bArr, 0, 4096); read > 0; read = inputStream.read(bArr, 0, 4096)) {
                    fileOutputStream.write(bArr, 0, read);
                }
                Thread.interrupted();
                yfa.a(inputStream);
                return true;
            } catch (IOException e) {
                kg8.o("DownloadCache", "fail to download, e:", e);
                yfa.a(inputStream);
                return false;
            }
        } catch (Throwable th) {
            yfa.a(inputStream);
            throw th;
        }
    }

    public static synchronized ps5 e() {
        ps5 ps5;
        synchronized (ps5.class) {
            if (n == null) {
                tt7 tt7 = new tt7(zt4.f13129a.getExternalCacheDir(), oj5.g.f8082a);
                if (pv7.r(tt7)) {
                    n = new ps5(zt4.f13129a, tt7);
                } else {
                    throw new RuntimeException("fail to create: " + tt7.f());
                }
            }
            ps5 = n;
        }
        return ps5;
    }

    public final c a(fcb fcb, t5o t5o, URL url) {
        c cVar;
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    this.g = true;
                    if (pv7.r(this.c)) {
                        this.f = 0;
                        Cursor query = this.d.query(h, m, null, null, null, null, null);
                        if (query != null && query.moveToNext()) {
                            this.f = query.getLong(0);
                        }
                        if (query != null) {
                            query.close();
                        }
                        if (this.f > this.e) {
                            d();
                        }
                    } else {
                        throw new RuntimeException("cannot create " + this.c.f());
                    }
                }
            }
        }
        String url2 = url.toString();
        synchronized (this.f8664a) {
            c cVar2 = this.f8664a.get(url2);
            if (cVar2 != null) {
                f(cVar2.b);
                return cVar2;
            }
            d dVar = new d();
            synchronized (this.b) {
                c c2 = c(url2);
                if (c2 != null) {
                    f(c2.b);
                    return c2;
                }
                b bVar = this.b.get(url2);
                if (bVar == null) {
                    bVar = new b(url2);
                    this.b.put(url2, bVar);
                    bVar.c = t5o.i(bVar, bVar);
                }
                dVar.f8668a = bVar;
                bVar.b.add(dVar);
                synchronized (dVar) {
                    fcb.a(new qs5(dVar, 0));
                    while (!dVar.b && dVar.c == null) {
                        try {
                            dVar.wait();
                        } catch (InterruptedException e) {
                            kg8.K("DownloadCache", "ignore interrupt", e);
                        }
                    }
                    fcb.a(null);
                    cVar = dVar.c;
                }
                return cVar;
            }
        }
    }

    public final c c(String str) {
        c cVar;
        Cursor query = this.d.query(h, i, j, new String[]{String.valueOf(xw4.c(str)), str}, null, null, null);
        if (query == null) {
            if (query != null) {
                query.close();
            }
            return null;
        }
        try {
            if (query.moveToNext()) {
                tt7 tt7 = new tt7(query.getString(1));
                long j2 = (long) query.getInt(0);
                synchronized (this.f8664a) {
                    cVar = this.f8664a.get(str);
                    if (cVar == null) {
                        cVar = new c(j2, tt7);
                        this.f8664a.put(str, cVar);
                    }
                }
                query.close();
                return cVar;
            }
            query.close();
            return null;
        } catch (Throwable th) {
            try {
                query.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final synchronized void d() {
        boolean z;
        if (this.f > this.e) {
            Cursor query = this.d.query(h, k, null, null, null, null, l);
            if (query == null) {
                if (query != null) {
                    query.close();
                }
                return;
            }
            int i2 = 16;
            while (i2 > 0 && this.f > this.e && query.moveToNext()) {
                long j2 = query.getLong(0);
                String string = query.getString(2);
                long j3 = query.getLong(3);
                String string2 = query.getString(1);
                synchronized (this.f8664a) {
                    if (this.f8664a.get(string) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (!z) {
                    i2--;
                    this.f -= j3;
                    if (!new tt7(string2).d()) {
                        kg8.o("DownloadCache", "freeSomeSpaceIfNeed, delete file failed.", null);
                    }
                    this.d.delete(h, "_id = ?", new String[]{String.valueOf(j2)});
                }
            }
            query.close();
        }
    }

    public final void f(long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_access", Long.valueOf(System.currentTimeMillis()));
        if (this.d.update(h, contentValues, "_id = ?", new String[]{String.valueOf(j2)}) <= 0) {
            kg8.I("DownloadCache", "updateLastAccess update fail!");
        }
    }
}
