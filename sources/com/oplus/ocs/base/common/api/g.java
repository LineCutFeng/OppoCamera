package com.oplus.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.oplus.aiunit.vision.jr4;
import com.oplus.aiunit.vision.ldo;
import com.oplus.aiunit.vision.m9e;
import com.oplus.aiunit.vision.n9e;
import com.oplus.ocs.base.utils.CapabilityBaseLog;

/* loaded from: classes11.dex */
public final class g extends ldo {

    /* renamed from: a  reason: collision with root package name */
    public final BaseClientHandler f15979a;
    public n9e b;
    public m9e c;

    public g(Looper looper, BaseClientHandler baseClientHandler) {
        super(looper);
        this.f15979a = baseClientHandler;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        CapabilityBaseLog.i("BusinessHandler", "business handler what " + i);
        BaseClientHandler baseClientHandler = this.f15979a;
        if (i == 100) {
            n9e n9e = this.b;
            if (n9e != null) {
                n9e.a();
            }
            Message obtain = Message.obtain();
            obtain.what = 5;
            baseClientHandler.sendMessage(obtain);
        } else if (i == 101) {
            int i2 = message.arg1;
            m9e m9e = this.c;
            if (m9e != null) {
                m9e.a(new jr4(i2));
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 5;
            baseClientHandler.sendMessage(obtain2);
        }
    }
}
