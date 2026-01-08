package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class dd0 extends Lambda implements Function0<String> {
    final /* synthetic */ y6j $newRowMediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dd0(y6j y6j) {
        super(0);
        this.$newRowMediaItem = y6j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "calculateAlbumCountForUpdate: row is invalid " + this.$newRowMediaItem.c;
    }
}
