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
public abstract class DictUpdateAgentService extends BaseAgentService {

    /* loaded from: classes6.dex */
    public static class a extends z7l<DictUpdateAgentService> {
        public a(DictUpdateAgentService dictUpdateAgentService, Looper looper) {
            super(dictUpdateAgentService, looper);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.os.Message, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.z7l
        public final void a(Message message, DictUpdateAgentService dictUpdateAgentService) {
            DictUpdateAgentService dictUpdateAgentService2 = dictUpdateAgentService;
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
                dictUpdateAgentService2.c();
            } else if (i != 10) {
                switch (i) {
                    case 22:
                        bundle.clear();
                        bundle = dictUpdateAgentService2.g();
                        break;
                    case 23:
                        bundle.clear();
                        bundle = dictUpdateAgentService2.h();
                        break;
                    case 24:
                        dictUpdateAgentService2.f();
                        break;
                    case 25:
                        dictUpdateAgentService2.a();
                        break;
                }
            } else {
                data.getBoolean("need_delete_data", false);
                dictUpdateAgentService2.d();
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
