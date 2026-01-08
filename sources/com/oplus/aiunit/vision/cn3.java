package com.oplus.aiunit.vision;

import com.oplus.log.Settings;

/* compiled from: CloudNearLog.java */
/* loaded from: classes6.dex */
public final class cn3 implements Settings.IOpenIdProvider {
    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getDuid() {
        return ur3.a(tsb.b);
    }

    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getGuid() {
        return ur3.b(tsb.b);
    }

    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getOuid() {
        return ur3.c(tsb.b);
    }
}
