package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: CallProviderInterceptor.java */
/* loaded from: classes6.dex */
public final class tw2 implements x7b {
    @Override // com.oplus.aiunit.vision.x7b
    public final void a(agi agi) {
        Request request = agi.c;
        String componentName = request.getComponentName();
        if (((u7i) ((ConcurrentHashMap) yb7.b().c.b).get(componentName)) != null) {
            try {
                request.getActionName();
                if (agi.e) {
                    throw null;
                }
                throw null;
            } catch (Exception e) {
                k0c.c("CallProviderInterceptor", "fail to run static provider with componentName = %s and exception is %s", componentName, e.toString());
                agi.d.onReceive(Response.defaultErrorResponse());
            }
        } else {
            agi.a();
        }
    }
}
