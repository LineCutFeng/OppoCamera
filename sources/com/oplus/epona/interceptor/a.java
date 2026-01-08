package com.oplus.epona.interceptor;

import android.os.RemoteException;
import com.oplus.aiunit.vision.ac5;
import com.oplus.aiunit.vision.o0c;
import com.oplus.aiunit.vision.v7b;
import com.oplus.aiunit.vision.xb7;
import com.oplus.aiunit.vision.yfi;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.IRemoteTransfer;
import com.oplus.epona.ITransferCallback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;

/* compiled from: IPCInterceptor.java */
/* loaded from: classes5.dex */
public final class a implements v7b {
    @Override // com.oplus.aiunit.vision.v7b
    public final void a(yfi yfi) {
        ac5 ac5 = xb7.b().c;
        Request request = yfi.c;
        IRemoteTransfer asInterface = IRemoteTransfer.Stub.asInterface(ac5.a(request.getComponentName()));
        if (asInterface != null) {
            Call$Callback call$Callback = yfi.d;
            try {
                if (yfi.e) {
                    asInterface.asyncCall(request, new ITransferCallback.Stub(call$Callback) { // from class: com.oplus.epona.interceptor.IPCInterceptor$1
                        final /* synthetic */ Call$Callback val$callback;

                        {
                            this.val$callback = r2;
                        }

                        @Override // com.oplus.epona.ITransferCallback
                        public void onReceive(Response response) {
                            this.val$callback.onReceive(response);
                        }
                    });
                } else {
                    call$Callback.onReceive(asInterface.call(request));
                }
            } catch (RemoteException e) {
                while (true) {
                    o0c.b("Epona->IPCInterceptor", "fail to call %s#%s and exception is %s", request.getComponentName(), request.getActionName(), e.toString());
                    call$Callback.onReceive(Response.defaultErrorResponse());
                    return;
                }
            }
        } else {
            yfi.a();
        }
    }
}
