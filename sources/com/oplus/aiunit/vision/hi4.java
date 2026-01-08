package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class hi4 extends Lambda implements Function0<String> {
    final /* synthetic */ vhh $targetArtifact;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hi4(vhh vhh) {
        super(0);
        this.$targetArtifact = vhh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifyReplaceOldAssets: contains no targetArtifact , assetSlot = " + this.$targetArtifact.e();
    }
}
