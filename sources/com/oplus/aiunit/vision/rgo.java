package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.wgo;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.List;

/* compiled from: StdIDCache.java */
/* loaded from: classes11.dex */
public final class rgo extends xgo {

    /* compiled from: StdIDCache.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final rgo f9478a = new rgo();
    }

    @Override // com.oplus.aiunit.vision.xgo
    public final void c(Context context, List<String> list, boolean z) {
        g(OpenIDHelper.OUID, "", list);
        g("OUID_STATUS", "FALSE", list);
        wgo.b.f11690a.c(context, list, z);
    }

    public final void g(String str, String str2, List list) {
        if (list.contains(str)) {
            this.f12115a.put(str, new dho(str2, ugo.f(str) + System.currentTimeMillis()));
            list.remove(str);
        }
    }
}
