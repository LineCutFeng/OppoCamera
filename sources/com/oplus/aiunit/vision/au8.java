package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySyncManager.kt */
/* loaded from: classes9.dex */
public final class au8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public au8(int i) {
        super(0);
        this.$this_apply = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getMetaDataSyncResult debug " + this.$this_apply;
    }
}
