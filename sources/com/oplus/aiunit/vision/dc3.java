package com.oplus.aiunit.vision;

import android.os.IBinder;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class dc3 implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ec3 f3191a;

    public /* synthetic */ dc3(ec3 ec3) {
        this.f3191a = ec3;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        ec3 ec3 = this.f3191a;
        ec3.getClass();
        m8j.d("ClientConnection", "binderDied");
        ec3.c();
    }
}
