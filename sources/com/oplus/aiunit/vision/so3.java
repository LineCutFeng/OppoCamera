package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.client.platform.opensdk.pay.PayResponse;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayViewModel;

/* compiled from: CloudPayManager.java */
/* loaded from: classes6.dex */
public final class so3 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ro3 f10016a;

    public so3(ro3 ro3) {
        this.f10016a = ro3;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        String action = intent.getAction();
        ro3 ro3 = this.f10016a;
        el3.d("CloudPayManager", "onReceive--action:" + action);
        try {
            PayResponse parse = PayResponse.parse(intent.getStringExtra("response"));
            if (parse == null) {
                el3.b("CloudPayManager", "onReceive parse pay resp error");
                ((CloudPayViewModel) ro3).f1524a.postValue(Boolean.FALSE);
                return;
            }
            if ("nearme.pay.response".equals(action) && ((i = parse.mErrorCode) == 1001 || i == 50002)) {
                if (i == 1001) {
                    el3.h("CloudPayManager", "onReceive pay success");
                    ((CloudPayViewModel) ro3).f1524a.postValue(Boolean.TRUE);
                    return;
                }
                el3.b("CloudPayManager", "onReceive--pay error code :" + parse.mErrorCode);
            }
            ((CloudPayViewModel) ro3).f1524a.postValue(Boolean.FALSE);
        } catch (Exception e) {
            s65.a(e, new StringBuilder("onReceive error = "), "CloudPayManager");
            ((CloudPayViewModel) ro3).f1524a.postValue(Boolean.FALSE);
        }
    }
}
