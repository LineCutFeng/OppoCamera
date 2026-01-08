package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: CallComponentInterceptor.java */
/* loaded from: classes6.dex */
public final class mw2 implements x7b {
    @Override // com.oplus.aiunit.vision.x7b
    public final void a(agi agi) {
        Request request = agi.c;
        f06 f06 = (f06) ((ConcurrentHashMap) yb7.b().c.f6326a).get(request.getComponentName());
        if (f06 != null) {
            boolean z = agi.e;
            wv2 wv2 = agi.d;
            if (z) {
                f06.b(request, new kw2(request, wv2));
                return;
            }
            Response a2 = f06.a();
            k0c.b("CallComponentInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), a2);
            wv2.onReceive(a2);
            return;
        }
        agi.a();
    }
}
