package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes11.dex */
public final class kgo extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n9e f6306a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kgo(Looper looper, n9e n9e) {
        super(looper);
        this.f6306a = n9e;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        n9e n9e = this.f6306a;
        if (n9e != null) {
            n9e.a();
        }
    }
}
