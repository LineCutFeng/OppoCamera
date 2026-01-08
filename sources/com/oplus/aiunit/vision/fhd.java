package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.networkaccess.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.Map;
import java.util.UUID;

/* compiled from: NetSend.java */
/* loaded from: classes9.dex */
public final class fhd {
    public static volatile fhd b;

    /* renamed from: a  reason: collision with root package name */
    public final fw5 f4137a = new fw5();

    public static fhd b() {
        if (b == null) {
            synchronized (fhd.class) {
                if (b == null) {
                    b = new fhd();
                }
            }
        }
        return b;
    }

    public final pyi a(String str, Map map, tu1 tu1, dea dea, vvd vvd) {
        if (dea != null && !dea.a()) {
            return pyi.d(4, "");
        }
        long currentTimeMillis = System.currentTimeMillis();
        Context context = zt4.f13129a;
        if (!NetworkMonitor.d) {
            return pyi.d(2, context.getString(R$string.common_text_net_disabled));
        }
        fw5 fw5 = this.f4137a;
        String uuid = UUID.randomUUID().toString();
        fw5.getClass();
        s09 s09 = new s09(str, uuid, map, tu1);
        this.f4137a.getClass();
        pyi a2 = fw5.a(s09).a(vvd);
        xn.c(currentTimeMillis, new StringBuilder("get request time :"), "NetSend", null);
        return a2;
    }
}
