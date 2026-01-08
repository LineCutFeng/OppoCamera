package com.oplus.aiunit.vision;

import com.oplus.log.Settings;

/* compiled from: HLogManager.java */
/* loaded from: classes11.dex */
public final class pm9 implements Settings.IOpenIdProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t8l f8566a;

    public pm9(t8l t8l) {
        this.f8566a = t8l;
    }

    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getDuid() {
        t8l t8l = this.f8566a;
        if (t8l != null) {
            return t8l.f10252a;
        }
        return null;
    }

    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getGuid() {
        return "";
    }

    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getOuid() {
        t8l t8l = this.f8566a;
        if (t8l != null) {
            return t8l.b;
        }
        return null;
    }
}
