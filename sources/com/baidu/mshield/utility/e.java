package com.baidu.mshield.utility;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: HandlerHelper.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f983a = new e();
    public HandlerThread b = new HandlerThread("rp_th", 10);
    public Handler c = new Handler(this.b.getLooper());

    public e() {
        b();
    }

    public static Looper a() {
        return f983a.c.getLooper();
    }

    public final void b() {
        this.b.start();
    }
}
