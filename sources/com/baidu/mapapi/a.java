package com.baidu.mapapi;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: BDMapSDKThreadPoolHelper.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static ExecutorService f577a;

    public static ExecutorService a() {
        if (f577a == null) {
            b();
        }
        return f577a;
    }

    public static synchronized void b() {
        synchronized (a.class) {
            if (f577a == null) {
                f577a = Executors.newCachedThreadPool();
            }
        }
    }
}
