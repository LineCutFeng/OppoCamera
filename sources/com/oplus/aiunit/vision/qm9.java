package com.oplus.aiunit.vision;

import com.oplus.log.Settings;

/* compiled from: HLogManager.java */
/* loaded from: classes11.dex */
public final class qm9 implements Settings.IImeiProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f9061a;

    public qm9(String str) {
        this.f9061a = str;
    }

    @Override // com.oplus.log.Settings.IImeiProvider
    public final String getImei() {
        return this.f9061a;
    }
}
