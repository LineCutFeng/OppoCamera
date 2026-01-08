package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySyncManager.kt */
/* loaded from: classes9.dex */
public final class xt8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $lastVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xt8(int i) {
        super(0);
        this.$lastVersion = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("clearSyncInfoOnUpdate, version from: "), this.$lastVersion, " to: 3");
    }
}
