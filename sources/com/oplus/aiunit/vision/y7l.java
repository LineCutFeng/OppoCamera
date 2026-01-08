package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: StaticHandler.java */
/* loaded from: classes9.dex */
public abstract class y7l<T> extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<T> f12446a;

    public y7l(T t, Looper looper) {
        super(looper);
        this.f12446a = new WeakReference<>(t);
    }

    public abstract void a(Message message, T t);

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        T t = this.f12446a.get();
        if (t == null) {
            kg8.I("StaticHandler", "mRef.get is null.");
            return;
        }
        a(message, t);
        super.handleMessage(message);
    }
}
