package com.oplus.epona.interceptors;

import com.oplus.aiunit.vision.bn4;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.ITransferCallback;
import com.oplus.epona.Response;

/* loaded from: classes5.dex */
class CompatIPCInterceptor$2 extends ITransferCallback.Stub {
    final /* synthetic */ bn4 this$0;
    final /* synthetic */ Call$Callback val$callback;

    public CompatIPCInterceptor$2(bn4 bn4, Call$Callback call$Callback) {
        this.val$callback = call$Callback;
    }

    @Override // com.oplus.epona.ITransferCallback
    public void onReceive(Response response) {
        this.val$callback.onReceive(response);
    }
}
