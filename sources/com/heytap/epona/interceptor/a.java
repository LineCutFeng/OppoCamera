package com.heytap.epona.interceptor;

import android.os.RemoteException;
import com.heytap.epona.IRemoteTransfer;
import com.heytap.epona.ITransferCallback;
import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.heytap.epona.ipc.local.RemoteTransfer;
import com.oplus.aiunit.vision.agi;
import com.oplus.aiunit.vision.k0c;
import com.oplus.aiunit.vision.wv2;
import com.oplus.aiunit.vision.x7b;

/* compiled from: CallIPCComponentInterceptor.java */
/* loaded from: classes6.dex */
public final class a implements x7b {
    @Override // com.oplus.aiunit.vision.x7b
    public final void a(agi agi) {
        RemoteTransfer instance = RemoteTransfer.getInstance();
        Request request = agi.c;
        IRemoteTransfer findRemoteTransfer = instance.findRemoteTransfer(request.getComponentName());
        if (findRemoteTransfer != null) {
            wv2 wv2 = agi.d;
            try {
                if (agi.e) {
                    findRemoteTransfer.asyncCall(request, new ITransferCallback.Stub(request, wv2) { // from class: com.heytap.epona.interceptor.CallIPCComponentInterceptor$1
                        final /* synthetic */ wv2 val$callback;
                        final /* synthetic */ Request val$request;

                        {
                            this.val$request = r2;
                            this.val$callback = r3;
                        }

                        @Override // com.heytap.epona.ITransferCallback
                        public void onReceive(Response response) {
                            k0c.b("CallIPCComponentInterceptor", "Component(%s).Action(%s) response : %s", this.val$request.getComponentName(), this.val$request.getActionName(), response);
                            this.val$callback.onReceive(response);
                        }
                    });
                    return;
                }
                Response call = findRemoteTransfer.call(request);
                k0c.b("CallIPCComponentInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), call);
                wv2.onReceive(call);
            } catch (RemoteException e) {
                while (true) {
                    k0c.c("CallIPCComponentInterceptor", "fail to call %s#%s and exception is %s", request.getComponentName(), request.getActionName(), e.toString());
                    wv2.onReceive(Response.defaultErrorResponse());
                    return;
                }
            }
        } else {
            agi.a();
        }
    }
}
