package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: StaticHandler.java */
/* loaded from: classes6.dex */
public class z7l<T> extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<T> f12875a;

    public z7l(T t, Looper looper) {
        super(looper);
        this.f12875a = new WeakReference<>(t);
    }

    public void a(Message message, T t) {
        throw null;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        T t = this.f12875a.get();
        if (t == null) {
            bw4.g("StaticHandler", "ref.get is null.");
            return;
        }
        a(message, t);
        super.handleMessage(message);
    }
}
