package com.heytap.cloud.sdk.ocr;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import com.heytap.cloud.sdk.account.Account;
import com.heytap.cloud.sdk.ocr.BaseAgentService;
import com.oplus.aiunit.vision.z7l;

/* loaded from: classes6.dex */
public abstract class OrcAgentService extends BaseAgentService {

    /* loaded from: classes6.dex */
    public static class a extends z7l<OrcAgentService> {
        public a(OrcAgentService orcAgentService, Looper looper) {
            super(orcAgentService, looper);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.os.Message, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.z7l
        public final void a(Message message, OrcAgentService orcAgentService) {
            OrcAgentService orcAgentService2 = orcAgentService;
            Messenger messenger = message.replyTo;
            Bundle data = message.getData();
            data.setClassLoader(a.class.getClassLoader());
            Parcelable parcelable = data.getParcelable("ht_account");
            if (parcelable != null) {
                Account account = (Account) parcelable;
            }
            Bundle bundle = new Bundle();
            int i = message.what;
            if (i == 9) {
                orcAgentService2.c();
            } else if (i == 10) {
                data.getBoolean("need_delete_data", false);
                orcAgentService2.d();
            } else if (i != 25) {
                switch (i) {
                    case 19:
                        bundle.clear();
                        bundle = orcAgentService2.g();
                        break;
                    case 20:
                        bundle.clear();
                        bundle = orcAgentService2.h();
                        break;
                    case 21:
                        orcAgentService2.f();
                        break;
                }
            } else {
                orcAgentService2.a();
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

    public abstract void f();

    public abstract Bundle g();

    public abstract Bundle h();
}
