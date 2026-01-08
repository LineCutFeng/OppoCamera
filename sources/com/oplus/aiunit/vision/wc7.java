package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.ActivityRecognizeEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ExceptionDao.java */
/* loaded from: classes6.dex */
public final class wc7 {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f11642a = new Object();

    /* compiled from: ExceptionDao.java */
    /* loaded from: classes6.dex */
    public class a implements Iterator<List<ExceptionEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f11643a = new ArrayList();
        public boolean b = true;
        public long c = 0;

        public a() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:29:0x0085  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0098  */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.ArrayList next() {
            /*
                r15 = this;
                java.util.ArrayList r0 = r15.f11643a
                r0.clear()
                java.lang.Object r0 = com.oplus.aiunit.vision.wc7.f11642a
                monitor-enter(r0)
                r1 = 20
                r2 = 0
                r3 = 1
                r4 = 0
                android.database.sqlite.SQLiteDatabase r14 = com.oplus.aiunit.vision.unm.c()     // Catch: Exception -> 0x006c, all -> 0x0059
                r14.beginTransaction()     // Catch: Exception -> 0x006d, all -> 0x0057
                java.lang.String r8 = "_id >=?"
                java.lang.String[] r9 = new java.lang.String[r3]     // Catch: Exception -> 0x006d, all -> 0x0057
                long r5 = r15.c     // Catch: Exception -> 0x006d, all -> 0x0057
                java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: Exception -> 0x006d, all -> 0x0057
                r9[r2] = r5     // Catch: Exception -> 0x006d, all -> 0x0057
                java.lang.String r6 = "table_exception_cache"
                r7 = 0
                r10 = 0
                r11 = 0
                java.lang.String r12 = "_id asc"
                java.lang.String r13 = java.lang.String.valueOf(r1)     // Catch: Exception -> 0x006d, all -> 0x0057
                r5 = r14
                android.database.Cursor r4 = r5.query(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: Exception -> 0x006d, all -> 0x0057
                if (r4 == 0) goto L_0x0047
                boolean r5 = r4.moveToFirst()     // Catch: Exception -> 0x006d, all -> 0x0057
                if (r5 == 0) goto L_0x0047
            L_0x0038:
                java.util.ArrayList r5 = r15.f11643a     // Catch: Exception -> 0x006d, all -> 0x0057
                com.oplus.aiunit.vision.ExceptionEntity r6 = com.oplus.aiunit.vision.ExceptionEntity.a(r4)     // Catch: Exception -> 0x006d, all -> 0x0057
                r5.add(r6)     // Catch: Exception -> 0x006d, all -> 0x0057
                boolean r5 = r4.moveToNext()     // Catch: Exception -> 0x006d, all -> 0x0057
                if (r5 != 0) goto L_0x0038
            L_0x0047:
                r14.setTransactionSuccessful()     // Catch: Exception -> 0x006d, all -> 0x0057
                com.oplus.aiunit.vision.wc7 r5 = com.oplus.aiunit.vision.wc7.this     // Catch: all -> 0x0055
                r5.getClass()     // Catch: all -> 0x0055
                com.oplus.aiunit.vision.wc7.a(r4)     // Catch: all -> 0x0055
            L_0x0052:
                com.oplus.aiunit.vision.wc7 r4 = com.oplus.aiunit.vision.wc7.this     // Catch: all -> 0x0055
                goto L_0x0076
            L_0x0055:
                r15 = move-exception
                goto L_0x009e
            L_0x0057:
                r1 = move-exception
                goto L_0x005b
            L_0x0059:
                r1 = move-exception
                r14 = r4
            L_0x005b:
                com.oplus.aiunit.vision.wc7 r2 = com.oplus.aiunit.vision.wc7.this     // Catch: all -> 0x0055
                r2.getClass()     // Catch: all -> 0x0055
                com.oplus.aiunit.vision.wc7.a(r4)     // Catch: all -> 0x0055
                com.oplus.aiunit.vision.wc7 r15 = com.oplus.aiunit.vision.wc7.this     // Catch: all -> 0x0055
                r15.getClass()     // Catch: all -> 0x0055
                com.oplus.aiunit.vision.wc7.c(r14)     // Catch: all -> 0x0055
                throw r1     // Catch: all -> 0x0055
            L_0x006c:
                r14 = r4
            L_0x006d:
                com.oplus.aiunit.vision.wc7 r5 = com.oplus.aiunit.vision.wc7.this     // Catch: all -> 0x0055
                r5.getClass()     // Catch: all -> 0x0055
                com.oplus.aiunit.vision.wc7.a(r4)     // Catch: all -> 0x0055
                goto L_0x0052
            L_0x0076:
                r4.getClass()     // Catch: all -> 0x0055
                com.oplus.aiunit.vision.wc7.c(r14)     // Catch: all -> 0x0055
                monitor-exit(r0)     // Catch: all -> 0x0055
                java.util.ArrayList r0 = r15.f11643a
                int r0 = r0.size()
                if (r0 <= 0) goto L_0x0096
                java.util.ArrayList r4 = r15.f11643a
                int r5 = r0 + -1
                java.lang.Object r4 = r4.get(r5)
                com.oplus.aiunit.vision.ExceptionEntity r4 = (com.oplus.aiunit.vision.ExceptionEntity) r4
                long r4 = r4.f1734a
                r6 = 1
                long r4 = r4 + r6
                r15.c = r4
            L_0x0096:
                if (r0 < r1) goto L_0x0099
                r2 = r3
            L_0x0099:
                r15.b = r2
                java.util.ArrayList r15 = r15.f11643a
                return r15
            L_0x009e:
                monitor-exit(r0)     // Catch: all -> 0x0055
                throw r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wc7.a.next():java.util.ArrayList");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b;
        }

        @Override // java.util.Iterator
        public final void remove() {
            synchronized (wc7.f11642a) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    sQLiteDatabase = unm.c();
                    sQLiteDatabase.beginTransaction();
                    Iterator it = this.f11643a.iterator();
                    while (it.hasNext()) {
                        sQLiteDatabase.delete("table_exception_cache", "_id =?", new String[]{String.valueOf(((ExceptionEntity) it.next()).f1734a)});
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    wc7.this.getClass();
                    wc7.c(sQLiteDatabase);
                    throw th;
                }
                wc7.this.getClass();
                wc7.c(sQLiteDatabase);
            }
        }
    }

    /* compiled from: ExceptionDao.java */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final wc7 f11644a = new wc7();
    }

    public static void a(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(ContentValues contentValues, ExceptionEntity exceptionEntity, ExceptionEntity exceptionEntity2) {
        long j;
        contentValues.clear();
        contentValues.put("module_id", Long.valueOf(exceptionEntity.b));
        contentValues.put(ActivityRecognizeEvent.BUNDLE_KEY_EVENT_TIME, Long.valueOf(exceptionEntity.eventTime));
        contentValues.put("exception", exceptionEntity.exception);
        long j2 = exceptionEntity.count;
        if (exceptionEntity2 == null) {
            j = 0;
        } else {
            j = exceptionEntity2.count;
        }
        contentValues.put(GalleryOpenProvider.COLUMN_COUNT, Long.valueOf(j2 + j));
        contentValues.put("module_version", exceptionEntity.moduleVersion);
        contentValues.put("md5", exceptionEntity.md5);
        contentValues.put("kv_properties", exceptionEntity.kvProperties);
    }

    public static void c(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused) {
            }
        }
    }
}
