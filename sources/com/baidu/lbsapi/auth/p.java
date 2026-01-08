package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class p extends Thread {

    /* renamed from: a  reason: collision with root package name */
    Handler f560a = null;
    private Object b = new Object();
    private boolean c = false;

    public p() {
    }

    public void a() {
        if (b.f547a) {
            b.a("Looper thread quit()");
        }
        Handler handler = this.f560a;
        if (handler != null && handler.getLooper() != null) {
            this.f560a.getLooper().quit();
        }
    }

    public void b() {
        synchronized (this.b) {
            try {
                if (!this.c) {
                    this.b.wait();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void c() {
        synchronized (this.b) {
            this.c = true;
            this.b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f560a = new Handler();
        if (b.f547a) {
            b.a("new Handler() finish!!");
        }
        Looper.loop();
        if (b.f547a) {
            b.a("LooperThread run() thread id:" + String.valueOf(Thread.currentThread().getId()));
        }
    }

    public p(String str) {
        super(str);
    }
}
