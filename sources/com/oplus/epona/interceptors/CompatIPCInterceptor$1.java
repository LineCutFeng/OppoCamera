package com.oplus.epona.interceptors;

import com.heytap.epona.ITransferCallback;
import com.heytap.epona.Response;
import com.oplus.aiunit.vision.bn4;
import com.oplus.epona.Call$Callback;

/* loaded from: classes5.dex */
class CompatIPCInterceptor$1 extends ITransferCallback.Stub {
    final /* synthetic */ bn4 this$0;
    final /* synthetic */ Call$Callback val$callback;

    public CompatIPCInterceptor$1(bn4 bn4, Call$Callback call$Callback) {
        this.val$callback = call$Callback;
    }

    @Override // com.heytap.epona.ITransferCallback
    public void onReceive(Response response) {
        throw null;
    }
}
