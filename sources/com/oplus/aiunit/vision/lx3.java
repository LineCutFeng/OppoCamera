package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.assets.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class lx3 extends Lambda implements Function0<String> {
    final /* synthetic */ b71 $asset;
    final /* synthetic */ b $assetError;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lx3(b71 b71, b bVar) {
        super(0);
        this.$asset = b71;
        this.$assetError = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        b71 b71 = this.$asset;
        b bVar = this.$assetError;
        return "[onAssetRefreshError] for Asset: " + b71 + ", errorCode=" + bVar;
    }
}
