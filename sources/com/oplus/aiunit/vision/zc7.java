package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.xc7;
import java.lang.Thread;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* compiled from: ExceptionHandler.java */
/* loaded from: classes11.dex */
public final class zc7 implements Thread.UncaughtExceptionHandler {
    public static volatile zc7 g;
    public final Handler e;

    /* renamed from: a  reason: collision with root package name */
    public final rc7 f12930a = new rc7();
    public final HashSet c = new HashSet();
    public final ExecutorService d = Executors.newSingleThreadExecutor();
    public int f = 0;
    public final Thread.UncaughtExceptionHandler b = Thread.getDefaultUncaughtExceptionHandler();

    /* compiled from: ExceptionHandler.java */
    /* loaded from: classes11.dex */
    public class a implements Callable<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Set f12931a;
        public final /* synthetic */ Thread b;
        public final /* synthetic */ Throwable c;

        public a(HashSet hashSet, Thread thread, Throwable th) {
            this.f12931a = hashSet;
            this.b = thread;
            this.c = th;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final Boolean call() {
            int i;
            Cursor cursor;
            SQLiteDatabase sQLiteDatabase;
            Cursor cursor2;
            Throwable th;
            boolean z;
            String str;
            ArrayList arrayList = new ArrayList();
            for (qmm qmm : this.f12931a) {
                arrayList.add(qmm.b);
            }
            Thread thread = this.b;
            Throwable th2 = this.c;
            HashMap hashMap = new HashMap();
            Iterator it = arrayList.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                fd7 fd7 = (fd7) it.next();
                fd7.getClass();
                fd7.c = Log.getStackTraceString(th2);
                if (fd7.b.filter(thread, th2)) {
                    v9a v9a = fd7.b;
                    yc7 yc7 = new yc7();
                    yc7.moduleId = fd7.f4085a;
                    try {
                        v9a.getKvProperties();
                        yc7.kvProperties = fd7.a(null).toString();
                    } catch (Exception unused) {
                    }
                    yc7.moduleVersion = v9a.getModuleVersion();
                    String str2 = fd7.c;
                    yc7.exception = str2;
                    char[] cArr = l2c.f6595a;
                    if (TextUtils.isEmpty(str2)) {
                        str = "";
                    } else {
                        byte[] bytes = str2.getBytes();
                        MessageDigest messageDigest = l2c.b;
                        messageDigest.update(bytes);
                        byte[] digest = messageDigest.digest();
                        int length = digest.length;
                        StringBuffer stringBuffer = new StringBuffer(length * 2);
                        int i2 = length + 0;
                        while (i < i2) {
                            byte b = digest[i];
                            char[] cArr2 = l2c.f6595a;
                            char c = cArr2[(b & 240) >> 4];
                            char c2 = cArr2[b & Ascii.SI];
                            stringBuffer.append(c);
                            stringBuffer.append(c2);
                            i++;
                        }
                        str = stringBuffer.toString();
                    }
                    yc7.md5 = str;
                    yc7.eventTime = System.currentTimeMillis();
                    long j = yc7.moduleId;
                    if (!hashMap.containsKey(Long.valueOf(j))) {
                        hashMap.put(Long.valueOf(j), yc7);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(hashMap.values());
            Object obj = xc7.f12050a;
            xc7.b.f12052a.getClass();
            char c3 = 1;
            if (!arrayList2.isEmpty()) {
                try {
                    synchronized (xc7.f12050a) {
                        try {
                            sQLiteDatabase = tnm.c();
                            try {
                                sQLiteDatabase.beginTransaction();
                                ContentValues contentValues = new ContentValues();
                                Iterator it2 = arrayList2.iterator();
                                Cursor cursor3 = null;
                                while (it2.hasNext()) {
                                    try {
                                        yc7 yc72 = (yc7) it2.next();
                                        String[] strArr = new String[2];
                                        strArr[i] = String.valueOf(yc72.moduleId);
                                        strArr[c3] = yc72.md5;
                                        cursor3 = sQLiteDatabase.query("table_exception_cache", null, "module_id =? AND md5 =? ", strArr, null, null, null);
                                        if (cursor3 == null || !cursor3.moveToFirst()) {
                                            z = false;
                                            xc7.b(contentValues, yc72, null);
                                            sQLiteDatabase.insert("table_exception_cache", null, contentValues);
                                        } else {
                                            xc7.b(contentValues, yc72, yc7.a(cursor3));
                                            sQLiteDatabase.update("table_exception_cache", contentValues, "module_id =? AND md5 =? ", strArr);
                                            z = false;
                                        }
                                        xc7.a(cursor3);
                                        c3 = 1;
                                        i = 0;
                                    } catch (Exception unused2) {
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor2 = cursor3;
                                        xc7.a(cursor2);
                                        xc7.c(sQLiteDatabase);
                                        throw th;
                                    }
                                }
                                sQLiteDatabase.setTransactionSuccessful();
                                cursor = cursor3;
                            } catch (Exception unused3) {
                                cursor = null;
                            } catch (Throwable th4) {
                                th = th4;
                                cursor2 = null;
                            }
                        } catch (Exception unused4) {
                            sQLiteDatabase = null;
                            cursor = null;
                        } catch (Throwable th5) {
                            th = th5;
                            sQLiteDatabase = null;
                            cursor2 = null;
                        }
                        xc7.a(cursor);
                        xc7.c(sQLiteDatabase);
                    }
                } finally {
                }
            }
            zc7 zc7 = zc7.this;
            int i3 = zc7.f + 1;
            zc7.f = i3;
            if (i3 >= 5) {
                zc7.f = 0;
                zc7.e.postDelayed(new bd7(zc7), 0);
            }
            return Boolean.TRUE;
        }
    }

    public zc7() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.e = handler;
        Thread.setDefaultUncaughtExceptionHandler(this);
        handler.postDelayed(new bd7(this), 5000);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        FutureTask futureTask = new FutureTask(new a(new HashSet(this.c), thread, th));
        this.d.execute(futureTask);
        try {
            futureTask.get();
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Exception unused) {
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Throwable th2) {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
            throw th2;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
