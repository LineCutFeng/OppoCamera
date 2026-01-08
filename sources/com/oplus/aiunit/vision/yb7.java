package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Epona.java */
/* loaded from: classes6.dex */
public final class yb7 {
    public static yb7 h;
    public Application d;
    public Context f;
    public static final Object g = new Object();
    public static final AtomicBoolean i = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f12481a = new ArrayList();
    public final ki2 c = new ki2(2);
    public final r6j b = new r6j();
    public final yt e = new yt();

    public static Context a() {
        return b().f;
    }

    public static yb7 b() {
        synchronized (g) {
            if (h == null) {
                h = new yb7();
            }
        }
        return h;
    }
}
