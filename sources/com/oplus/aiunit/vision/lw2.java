package com.oplus.aiunit.vision;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;

/* compiled from: CallComponentInterceptor.java */
/* loaded from: classes5.dex */
public final class lw2 implements v7b {
    @Override // com.oplus.aiunit.vision.v7b
    public final void a(yfi yfi) {
        Request request = yfi.c;
        String componentName = request.getComponentName();
        String actionName = request.getActionName();
        e06 e06 = xb7.b().g.f11592a.get(componentName);
        if (e06 != null) {
            String callerPackageName = request.getCallerPackageName();
            boolean z = yfi.e;
            Call$Callback call$Callback = yfi.d;
            if (z) {
                e06.b(request, new jw2(callerPackageName, componentName, actionName, call$Callback));
                return;
            }
            Response a2 = e06.a();
            o0c.a("Epona->CallComponentInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", callerPackageName, componentName, actionName, a2);
            call$Callback.onReceive(a2);
            return;
        }
        yfi.a();
    }
}
