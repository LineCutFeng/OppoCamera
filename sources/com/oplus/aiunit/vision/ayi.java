package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: ResourceRecycler.java */
/* loaded from: classes5.dex */
public final class ayi {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2152a;
    public final Handler b = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: ResourceRecycler.java */
    /* loaded from: classes5.dex */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((zwi) message.obj).recycle();
            return true;
        }
    }

    public final synchronized void a(zwi<?> zwi, boolean z) {
        if (!this.f2152a && !z) {
            this.f2152a = true;
            zwi.recycle();
            this.f2152a = false;
        }
        this.b.obtainMessage(1, zwi).sendToTarget();
    }
}
