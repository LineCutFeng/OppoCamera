package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTypeAlbumSet.kt */
/* loaded from: classes8.dex */
public final class apc extends Lambda implements Function0<String> {
    final /* synthetic */ int $mediaType;
    final /* synthetic */ int $scene;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public apc(int i, int i2) {
        super(0);
        this.$mediaType = i;
        this.$scene = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "queryAlbums: err mediaType=" + this.$mediaType + " scene=" + this.$scene;
    }
}
