package com.baidu.xclient.gdid.j;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes5.dex */
public class b extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
    public static b f1242a;
    public static Handler b;

    public b() {
        super("BackgroundThread", 10);
    }

    public static b a() {
        b bVar;
        synchronized (b.class) {
            c();
            bVar = f1242a;
        }
        return bVar;
    }

    public static Handler b() {
        Handler handler;
        synchronized (b.class) {
            c();
            handler = b;
        }
        return handler;
    }

    public static void c() {
        if (f1242a == null) {
            b bVar = new b();
            f1242a = bVar;
            bVar.start();
            b = new Handler(f1242a.getLooper());
        }
    }

    public void a(Runnable runnable) {
        if (runnable != null) {
            try {
                b().post(runnable);
            } catch (Throwable th) {
                d.a(th);
            }
        }
    }
}
