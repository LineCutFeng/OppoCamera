package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;

/* compiled from: MainSwitchHandler.java */
/* loaded from: classes9.dex */
public final class t3c extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public static volatile t3c f10199a;

    public t3c() {
        super(Looper.getMainLooper());
    }

    public static t3c a() {
        if (f10199a == null) {
            synchronized (t3c.class) {
                if (f10199a == null) {
                    f10199a = new t3c();
                }
            }
        }
        return f10199a;
    }
}
