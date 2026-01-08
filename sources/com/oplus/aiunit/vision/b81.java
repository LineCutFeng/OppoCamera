package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AssetRefresher.kt */
/* loaded from: classes8.dex */
public final class b81 extends Lambda implements Function0<String> {
    final /* synthetic */ b71 $asset;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b81(b71 b71) {
        super(0);
        this.$asset = b71;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        b71 b71 = this.$asset;
        return "[refreshAsset] ignore, not a MediaAssetCtrl, asset=" + b71;
    }
}
