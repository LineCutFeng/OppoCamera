package com.oplus.aiunit.vision;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.provider.ProviderInfo;
import java.lang.reflect.InvocationTargetException;

/* compiled from: CallProviderInterceptor.java */
/* loaded from: classes5.dex */
public final class sw2 implements v7b {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x001e */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.epona.Call$Callback */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.oplus.epona.Response] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    @Override // com.oplus.aiunit.vision.v7b
    public final void a(yfi yfi) {
        String str = "Epona->CallProviderInterceptor";
        Request request = yfi.c;
        String componentName = request.getComponentName();
        String callerPackageName = request.getCallerPackageName();
        ProviderInfo providerInfo = xb7.b().g.b.get(componentName);
        if (providerInfo != null) {
            Call$Callback call$Callback = yfi.d;
            try {
                String actionName = request.getActionName();
                if (yfi.e) {
                    providerInfo.getMethod(actionName).invoke(null, request, new Call$Callback(callerPackageName, componentName, actionName, call$Callback) { // from class: com.oplus.aiunit.vision.qw2

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ String f9192a;
                        public final /* synthetic */ String b;
                        public final /* synthetic */ String c;
                        public final /* synthetic */ Call$Callback d;

                        {
                            this.f9192a = r1;
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                        }

                        @Override // com.oplus.epona.Call$Callback
                        public final void onReceive(Response response) {
                            o0c.a("Epona->CallProviderInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", this.f9192a, this.b, this.c, response);
                            this.d.onReceive(response);
                        }
                    });
                    return;
                }
                Response response = (Response) providerInfo.getMethod(actionName).invoke(null, request);
                o0c.a(str, "Caller(%s) call component(%s) action(%s) response:(%s)", callerPackageName, componentName, actionName, response);
                call$Callback.onReceive(response);
            } catch (Exception e) {
                while (true) {
                    if (e instanceof InvocationTargetException) {
                        InvocationTargetException invocationTargetException = (InvocationTargetException) e;
                        o0c.b(str, "InvocationTargetException happened with component(%s) Exception: %s", componentName, invocationTargetException.getTargetException());
                        str = Response.errorResponse(String.format("InvocationTargetException happened with component(%s) Exception: %s", componentName, invocationTargetException.getTargetException()));
                    } else {
                        o0c.b(str, "fail to run static provider with componentName(%s) cause: %s ", componentName, e.toString());
                        str = Response.errorResponse(String.format("fail to run static provider with componentName(%s) cause: %s ", componentName, e));
                    }
                    call$Callback.onReceive(str);
                    return;
                }
            }
        } else {
            yfi.a();
        }
    }
}
