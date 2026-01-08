package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: WhiteScreenLoadingHelper.java */
/* loaded from: classes8.dex */
public final class q1o extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t1o f8781a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q1o(t1o t1o, Looper looper) {
        super(looper);
        this.f8781a = t1o;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        t1o t1o = this.f8781a;
        if (i == 1) {
            q1o q1o = t1o.f;
            q1o.removeCallbacks(t1o.f10183a);
            q1o.post(t1o.f10183a);
        } else if (i == 2) {
            q1o q1o2 = t1o.f;
            q1o2.removeCallbacks(t1o.f10183a);
            q1o2.removeCallbacks(t1o.b);
            q1o2.post(t1o.b);
        }
        super.handleMessage(message);
    }
}
