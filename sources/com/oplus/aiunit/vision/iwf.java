package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class iwf extends Lambda implements Function0<String> {
    final /* synthetic */ fue $sourceAlbumPath;
    final /* synthetic */ fue $targetAlbumPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iwf(fue fue, fue fue2) {
        super(0);
        this.$sourceAlbumPath = fue;
        this.$targetAlbumPath = fue2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateNewSlotForResult, sourceAlbumPath=" + this.$sourceAlbumPath + ", targetAlbumPath=" + this.$targetAlbumPath;
    }
}
