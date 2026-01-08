package com.oplus.aiunit.vision;

import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import org.json.JSONException;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class uz4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11034a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uz4(a05 a05, l93 l93, String str) {
        this.c = a05;
        this.d = l93;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11034a;
        String str = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                a05 a05 = (a05) obj2;
                l93 l93 = (l93) obj;
                a05.getClass();
                try {
                    n6n n6n = new n6n();
                    int b = l93.b(n6n);
                    if (Thread.currentThread().isInterrupted()) {
                        a0c.a("CryptoCore", "checkBizCert current thread is interrupted while upgrading " + str + " certificate.");
                        return;
                    } else if (b == 200) {
                        a05.j.c(str).a(n6n);
                        return;
                    } else {
                        return;
                    }
                } catch (BizDataNotFoundException | InvalidArgumentException | JSONException e) {
                    while (true) {
                        StringBuilder sb = new StringBuilder("checkBizCert download ");
                        sb.append(str);
                        str = " certificate error. ";
                        sb.append(str);
                        sb.append(e);
                        a0c.b("CryptoCore", sb.toString());
                        return;
                    }
                }
            default:
                AcAccountScheduler.requestFinish$lambda$3((AcAccountScheduler) obj2, str, obj);
                return;
        }
    }

    public /* synthetic */ uz4(AcAccountScheduler acAccountScheduler, String str, Object obj) {
        this.c = acAccountScheduler;
        this.b = str;
        this.d = obj;
    }
}
