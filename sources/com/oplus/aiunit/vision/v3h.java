package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class v3h extends Lambda implements Function0<String> {
    final /* synthetic */ wmc $mediaSet;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v3h(wmc wmc) {
        super(0);
        this.$mediaSet = wmc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildCoverItems, cover item is not ready, skip, mediaSet = " + this.$mediaSet;
    }
}
