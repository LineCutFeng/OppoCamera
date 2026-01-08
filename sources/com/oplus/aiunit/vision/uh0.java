package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumReloadTask.kt */
/* loaded from: classes8.dex */
public final class uh0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $cacheDataArrIndex;
    final /* synthetic */ int $index;
    final /* synthetic */ vbb $oldViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uh0(int i, int i2, vbb vbb) {
        super(0);
        this.$index = i;
        this.$cacheDataArrIndex = i2;
        this.$oldViewData = vbb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildItemInfoIfNeed no update UI，only update item,index:" + this.$index + "->" + this.$cacheDataArrIndex + ", " + this.$oldViewData;
    }
}
