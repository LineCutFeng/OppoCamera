package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: AcNetRequestSpManager.java */
/* loaded from: classes6.dex */
public final class sr {
    public static volatile sr c;

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f10043a;
    public final SharedPreferences.Editor b;

    public sr(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("ac_net_request", 0);
        this.f10043a = sharedPreferences;
        this.b = sharedPreferences.edit();
    }

    public static sr a(Context context) {
        if (c == null) {
            synchronized (sr.class) {
                if (c == null) {
                    c = new sr(context);
                }
            }
        }
        return c;
    }
}
