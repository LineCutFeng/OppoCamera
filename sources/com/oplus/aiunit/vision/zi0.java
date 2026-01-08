package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetReloadTask.kt */
/* loaded from: classes8.dex */
public final class zi0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $cacheDataArrIndex;
    final /* synthetic */ int $index;
    final /* synthetic */ AlbumViewData $oldViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zi0(int i, int i2, AlbumViewData albumViewData) {
        super(0);
        this.$index = i;
        this.$cacheDataArrIndex = i2;
        this.$oldViewData = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildItemInfoIfNeed no update UI，only update item,index:" + this.$index + "->" + this.$cacheDataArrIndex + ", " + this.$oldViewData;
    }
}
