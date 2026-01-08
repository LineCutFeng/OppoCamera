package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CacheAlbumHelper.kt */
/* loaded from: classes8.dex */
public final class rt2 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $updateCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rt2(Ref.IntRef intRef) {
        super(0);
        this.$updateCount = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateOrderedToTable updateCount=" + this.$updateCount.element;
    }
}
