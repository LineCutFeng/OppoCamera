package com.heytap.cloud.sdk.ocr;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import com.heytap.cloud.sdk.account.Account;
import com.heytap.cloud.sdk.ocr.BaseAgentService;
import com.oplus.aiunit.vision.bw4;
import com.oplus.aiunit.vision.z7l;

/* loaded from: classes6.dex */
public abstract class ClusterAgentService extends BaseAgentService {
    public static final /* synthetic */ int f = 0;

    /* loaded from: classes6.dex */
    public static class a extends z7l<ClusterAgentService> {
        public a(ClusterAgentService clusterAgentService, Looper looper) {
            super(clusterAgentService, looper);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.os.Message, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.z7l
        public final void a(Message message, ClusterAgentService clusterAgentService) {
            Parcelable parcelable;
            ClusterAgentService clusterAgentService2 = clusterAgentService;
            Messenger messenger = message.replyTo;
            int i = ClusterAgentService.f;
            bw4.f(3, "ClusterAgentService", " === msg.what = " + message.what + ", msg.arg1 = " + message.arg1);
            Bundle data = message.getData();
            data.setClassLoader(a.class.getClassLoader());
            if (data.containsKey("ht_account")) {
                parcelable = data.getParcelable("ht_account");
            } else {
                parcelable = null;
            }
            if (parcelable != null) {
                Account account = (Account) parcelable;
            }
            Bundle bundle = new Bundle();
            int i2 = message.what;
            if (i2 == 9) {
                clusterAgentService2.c();
            } else if (i2 == 10) {
                data.getBoolean("need_delete_data", false);
                clusterAgentService2.d();
            } else if (i2 != 25) {
                switch (i2) {
                    case 31:
                        bundle.clear();
                        bundle.putBoolean("sync_result", clusterAgentService2.j());
                        break;
                    case 32:
                        bundle.clear();
                        bundle.putBoolean("sync_result", clusterAgentService2.k());
                        break;
                    case 33:
                        bundle.clear();
                        bundle.putBoolean("sync_result", clusterAgentService2.i());
                        break;
                    case 34:
                        bundle.clear();
                        bundle.putBoolean("sync_result", clusterAgentService2.h());
                        break;
                    case 35:
                        bundle.clear();
                        bundle.putBoolean("sync_result", clusterAgentService2.l());
                        break;
                    case 36:
                        bundle.clear();
                        bundle.putBoolean("sync_result", clusterAgentService2.g());
                        break;
                    case 37:
                        bundle.clear();
                        bundle.putBoolean("sync_result", clusterAgentService2.f());
                        break;
                    case 38:
                        bundle.clear();
                        bundle.putBoolean("sync_result", clusterAgentService2.m());
                        break;
                }
            } else {
                clusterAgentService2.a();
            }
            if (message.arg1 == 1) {
                BaseAgentService.e(messenger, message.what, bundle);
            }
        }
    }

    @Override // com.heytap.cloud.sdk.ocr.BaseAgentService
    public final void b() {
        this.b = new BaseAgentService.a(this, getMainLooper(), new a(this, this.e.getLooper()), new a(this, this.d.getLooper()));
        this.c = new Messenger(this.b);
    }

    public abstract boolean f();

    public abstract boolean g();

    public abstract boolean h();

    public abstract boolean i();

    public abstract boolean j();

    public abstract boolean k();

    public abstract boolean l();

    public abstract boolean m();
}
