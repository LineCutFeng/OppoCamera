package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class wt3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ au3 f11846a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ wt3(au3 au3, boolean z) {
        this.f11846a = au3;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        au3 au3 = this.f11846a;
        au3.getClass();
        boolean e = AccountManager.f14172a.e();
        u4c.a("onLoginStatusChange, isLogin:", e, "CloudSyncStatusManager", 3);
        if (e) {
            au3.e.b();
            au3.x();
        } else {
            au3.b(this.b);
        }
        au3.v();
    }
}
