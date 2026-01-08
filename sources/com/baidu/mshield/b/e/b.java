package com.baidu.mshield.b.e;

import android.content.Context;
import android.net.NetworkInfo;
import com.baidu.mshield.b.c.a;

/* compiled from: ConnectivityManagerUtil.java */
/* loaded from: classes.dex */
public class b {
    public static NetworkInfo a(Context context) {
        a.a("---privacy getActiveNetworkInfo---" + System.currentTimeMillis());
        return com.baidu.sec.privacy.e.b.a(context).a();
    }
}
