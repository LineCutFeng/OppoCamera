package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.wc7;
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
/* loaded from: classes6.dex */
public final class ad7 implements Thread.UncaughtExceptionHandler {
    public static volatile ad7 g;
    public final Handler e;

    /* renamed from: a  reason: collision with root package name */
    public final sc7 f1872a = new sc7();
    public final HashSet c = new HashSet();
    public final ExecutorService d = Executors.newSingleThreadExecutor();
    public int f = 0;
    public final Thread.UncaughtExceptionHandler b = Thread.getDefaultUncaughtExceptionHandler();

    /* compiled from: ExceptionHandler.java */
    /* loaded from: classes6.dex */
    public class a implements Callable<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Set f1873a;
        public final /* synthetic */ Thread b;
        public final /* synthetic */ Throwable c;

        public a(HashSet hashSet, Thread thread, Throwable th) {
            this.f1873a = hashSet;
            this.b = thread;
            this.c = th;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final Boolean call() {
            int i;
            SQLiteDatabase sQLiteDatabase;
            Cursor cursor;
            Cursor cursor2;
            Throwable th;
            String str;
            ArrayList arrayList = new ArrayList();
            for (rmm rmm : this.f1873a) {
                arrayList.add(rmm.b);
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
                gd7 gd7 = (gd7) it.next();
                gd7.getClass();
                gd7.c = Log.getStackTraceString(th2);
                if (gd7.b.filter(thread, th2)) {
                    IExceptionProcess iExceptionProcess = gd7.b;
                    ExceptionEntity exceptionEntity = new ExceptionEntity();
                    exceptionEntity.b = gd7.f4537a;
                    try {
                        exceptionEntity.kvProperties = gd7.a(iExceptionProcess.getKvProperties()).toString();
                    } catch (Exception unused) {
                    }
                    exceptionEntity.moduleVersion = iExceptionProcess.getModuleVersion();
                    String str2 = gd7.c;
                    exceptionEntity.exception = str2;
                    char[] cArr = m2c.f7020a;
                    if (TextUtils.isEmpty(str2)) {
                        str = "";
                    } else {
                        byte[] bytes = str2.getBytes();
                        MessageDigest messageDigest = m2c.b;
                        messageDigest.update(bytes);
                        byte[] digest = messageDigest.digest();
                        int length = digest.length;
                        StringBuffer stringBuffer = new StringBuffer(length * 2);
                        int i2 = length + 0;
                        while (i < i2) {
                            byte b = digest[i];
                            char[] cArr2 = m2c.f7020a;
                            char c = cArr2[(b & 240) >> 4];
                            char c2 = cArr2[b & Ascii.SI];
                            stringBuffer.append(c);
                            stringBuffer.append(c2);
                            i++;
                        }
                        str = stringBuffer.toString();
                    }
                    exceptionEntity.md5 = str;
                    exceptionEntity.eventTime = System.currentTimeMillis();
                    long j = exceptionEntity.b;
                    if (!hashMap.containsKey(Long.valueOf(j))) {
                        hashMap.put(Long.valueOf(j), exceptionEntity);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(hashMap.values());
            Object obj = wc7.f11642a;
            wc7.b.f11644a.getClass();
            char c3 = 1;
            if (!arrayList2.isEmpty()) {
                try {
                    synchronized (wc7.f11642a) {
                        try {
                            sQLiteDatabase = unm.c();
                            try {
                                sQLiteDatabase.beginTransaction();
                                ContentValues contentValues = new ContentValues();
                                Iterator it2 = arrayList2.iterator();
                                Cursor cursor3 = null;
                                while (it2.hasNext()) {
                                    try {
                                        ExceptionEntity exceptionEntity2 = (ExceptionEntity) it2.next();
                                        String[] strArr = new String[2];
                                        strArr[i] = String.valueOf(exceptionEntity2.b);
                                        strArr[c3] = exceptionEntity2.md5;
                                        cursor3 = sQLiteDatabase.query("table_exception_cache", null, "module_id =? AND md5 =? ", strArr, null, null, null);
                                        if (cursor3 == null || !cursor3.moveToFirst()) {
                                            wc7.b(contentValues, exceptionEntity2, null);
                                            sQLiteDatabase.insert("table_exception_cache", null, contentValues);
                                        } else {
                                            wc7.b(contentValues, exceptionEntity2, ExceptionEntity.a(cursor3));
                                            sQLiteDatabase.update("table_exception_cache", contentValues, "module_id =? AND md5 =? ", strArr);
                                        }
                                        wc7.a(cursor3);
                                        c3 = 1;
                                        i = 0;
                                    } catch (Exception unused2) {
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor2 = cursor3;
                                        wc7.a(cursor2);
                                        wc7.c(sQLiteDatabase);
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
                            cursor = null;
                            sQLiteDatabase = null;
                        } catch (Throwable th5) {
                            th = th5;
                            cursor2 = null;
                            sQLiteDatabase = null;
                        }
                        wc7.a(cursor);
                        wc7.c(sQLiteDatabase);
                    }
                } finally {
                }
            }
            ad7 ad7 = ad7.this;
            int i3 = ad7.f + 1;
            ad7.f = i3;
            if (i3 >= 5) {
                ad7.f = 0;
                ad7.e.postDelayed(new cd7(ad7), 0);
            }
            return Boolean.TRUE;
        }
    }

    public ad7() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.e = handler;
        Thread.setDefaultUncaughtExceptionHandler(this);
        handler.postDelayed(new cd7(this), 5000);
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
