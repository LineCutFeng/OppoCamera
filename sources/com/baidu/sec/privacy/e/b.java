package com.baidu.sec.privacy.e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.baidu.sec.privacy.f.c;
import com.baidu.sec.privacy.f.e;

/* compiled from: PrvConnectivityManagerImpl.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static volatile b f1209a;
    public static Context b;

    public b(Context context) {
        b = context;
    }

    public static b a(Context context) {
        if (f1209a == null) {
            synchronized (b.class) {
                f1209a = new b(context);
            }
        }
        return f1209a;
    }

    @SuppressLint({"MissingPermission"})
    public NetworkInfo a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) b.getSystemService("connectivity");
            if (e.a(b, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable th) {
            c.a(th);
            return null;
        }
    }
}
