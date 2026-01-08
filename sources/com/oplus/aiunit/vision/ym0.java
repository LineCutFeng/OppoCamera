package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumViewModel.kt */
/* loaded from: classes8.dex */
public final class ym0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ym0(int i) {
        super(0);
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "freeViewDataThumbnail is null, index: " + this.$index;
    }
}
