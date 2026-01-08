package com.oplus.aiunit.vision;

import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HostConfigManager.kt */
/* loaded from: classes6.dex */
public final class d0a {
    public boolean b;
    public volatile boolean g;
    public final qx9 h;
    public final CloudConfigCtrl i;

    /* renamed from: a  reason: collision with root package name */
    public final String f3071a = "HostConfigManager";
    public final ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();
    public final LinkedHashMap d = new LinkedHashMap();
    public final Lazy e = LazyKt.lazy(new b0a(this));
    public final Lazy f = LazyKt.lazy(new a0a(this));

    public d0a(CloudConfigCtrl cloudConfigCtrl, qx9 qx9) {
        Intrinsics.checkNotNullParameter(qx9, "heyCenter");
        Intrinsics.checkNotNullParameter(cloudConfigCtrl, "cloudConfigCtrl");
        this.h = qx9;
        this.i = cloudConfigCtrl;
    }

    public final Pair<String, String> a(String str) {
        String str2;
        l8a l8a = (l8a) this.h.b(l8a.class);
        if (l8a != null) {
            str2 = l8a.f();
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        return new Pair<>(str, str2);
    }
}
