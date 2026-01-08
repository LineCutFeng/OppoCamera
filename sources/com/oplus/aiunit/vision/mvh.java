package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class mvh extends Lambda implements Function0<String> {
    final /* synthetic */ ioa $it;
    final /* synthetic */ int $pageLevel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mvh(int i, ioa ioa) {
        super(0);
        this.$pageLevel = i;
        this.$it = ioa;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCompareStateChanged: pageLevel = " + this.$pageLevel + " , preTexture = " + this.$it;
    }
}
