package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.v8l;
import com.oplus.log.Settings;
import kotlin.Lazy;

/* compiled from: HlogChannel.kt */
/* loaded from: classes9.dex */
public final class lz9 implements Settings.IOpenIdProvider {
    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getDuid() {
        Lazy<v8l> lazy = v8l.i;
        return v8l.b.a().e;
    }

    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getGuid() {
        Lazy<v8l> lazy = v8l.i;
        return v8l.b.a().f;
    }

    @Override // com.oplus.log.Settings.IOpenIdProvider
    public final String getOuid() {
        Lazy<v8l> lazy = v8l.i;
        return v8l.b.a().g;
    }
}
