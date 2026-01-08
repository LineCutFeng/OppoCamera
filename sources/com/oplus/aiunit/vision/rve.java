package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: PermissionCheck.java */
/* loaded from: classes6.dex */
public final class rve {
    public static rve d;

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f9651a = false;
    public Context b;
    public pd1 c;

    public static rve a() {
        if (d == null) {
            synchronized (rve.class) {
                if (d == null) {
                    d = new rve();
                }
            }
        }
        return d;
    }
}
