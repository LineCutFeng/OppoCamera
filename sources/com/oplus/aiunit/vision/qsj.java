package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionMainAlbumSetTabFragment.kt */
/* loaded from: classes8.dex */
public final class qsj extends Lambda implements Function0<String> {
    final /* synthetic */ int $mediaAlbumCount;
    final /* synthetic */ int $myAlbumsTotalCount;
    final /* synthetic */ int $shortcutAlbumCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qsj(int i, int i2, int i3) {
        super(0);
        this.$shortcutAlbumCount = i;
        this.$myAlbumsTotalCount = i2;
        this.$mediaAlbumCount = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isShowEmptyView: count=" + this.$shortcutAlbumCount + '+' + this.$myAlbumsTotalCount + '+' + this.$mediaAlbumCount;
    }
}
