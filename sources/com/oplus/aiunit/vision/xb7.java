package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.epona.Request;
import com.oplus.epona.interceptor.a;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Epona.java */
/* loaded from: classes5.dex */
public final class xb7 {
    public static xb7 n;
    public Application h;
    public Context j;
    public static final ac5 k = new ac5(0);
    public static final w41 l = new w41();
    public static final Object m = new Object();
    public static final AtomicBoolean o = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f12040a = new ConcurrentHashMap();
    public final ArrayList b = new ArrayList();
    public final ac5 c = k;
    public final w41 d = l;
    public final a e = new a();
    public final w7i g = new w7i();
    public final q6j f = new q6j();
    public final zt i = new zt();

    public static Context a() {
        return b().j;
    }

    public static xb7 b() {
        synchronized (m) {
            if (n == null) {
                n = new xb7();
            }
        }
        return n;
    }

    public static tfi c(Request request) {
        q6j q6j = b().f;
        q6j.getClass();
        return new tfi(q6j, request);
    }
}
