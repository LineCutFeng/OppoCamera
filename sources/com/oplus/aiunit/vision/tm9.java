package com.oplus.aiunit.vision;

import com.oplus.log.Logger;

/* compiled from: HLogManager.java */
/* loaded from: classes11.dex */
public final class tm9 {
    public static final boolean e;
    public static tm9 f;

    /* renamed from: a  reason: collision with root package name */
    public Logger f10417a = null;
    public boolean b = false;
    public boolean c = false;
    public String d;

    static {
        try {
            Class.forName(Logger.class.getName());
            e = true;
        } catch (Throwable unused) {
            e = false;
        }
    }

    public static tm9 a() {
        if (f == null) {
            synchronized (tm9.class) {
                if (f == null) {
                    f = new tm9();
                }
            }
        }
        return f;
    }
}
