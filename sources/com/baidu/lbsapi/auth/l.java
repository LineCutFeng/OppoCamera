package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
class l extends Handler {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ LBSAuthManager f556a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(LBSAuthManager lBSAuthManager, Looper looper) {
        super(looper);
        this.f556a = lBSAuthManager;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        b.a("handleMessage !!");
        LBSAuthManagerListener lBSAuthManagerListener = (LBSAuthManagerListener) LBSAuthManager.a().get(message.getData().getString("listenerKey"));
        b.a("handleMessage listener = " + lBSAuthManagerListener);
        if (lBSAuthManagerListener != null) {
            lBSAuthManagerListener.onAuthResult(message.what, message.obj.toString());
        }
    }
}
