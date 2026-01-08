package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;

/* compiled from: OCloudSyncDM.kt */
/* loaded from: classes9.dex */
public final class ynd implements AccountManager.e {
    @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
    public final void m() {
        kg8.e("OCloudSyncDM", "loginListener onLogin", null);
        AccountManager accountManager = AccountManager.f14172a;
        AccountManager.k(this);
    }

    @Override // com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.e
    public final void r(boolean z) {
        AccountManager accountManager = AccountManager.f14172a;
        AccountManager.k(this);
        e01.c().x();
    }
}
