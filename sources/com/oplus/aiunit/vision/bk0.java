package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class bk0 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $delCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bk0(Ref.IntRef intRef) {
        super(0);
        this.$delCount = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearCacheTable: del=" + this.$delCount.element;
    }
}
