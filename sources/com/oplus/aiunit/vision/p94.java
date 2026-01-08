package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageExportViewModel.kt */
/* loaded from: classes8.dex */
public final class p94 extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ sxi $resourceKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p94(qlc qlc, sxi sxi) {
        super(0);
        this.$mediaItem = qlc;
        this.$resourceKey = sxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[preloadThumbnail] mediaItem=" + this.$mediaItem + ", resourceKey=" + this.$resourceKey;
    }
}
