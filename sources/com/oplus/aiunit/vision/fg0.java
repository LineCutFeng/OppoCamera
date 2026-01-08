package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumGroupSortMediaObject.kt */
/* loaded from: classes8.dex */
public final class fg0 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $updateCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fg0(Ref.IntRef intRef) {
        super(0);
        this.$updateCount = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateData updateCount=" + this.$updateCount.element;
    }
}
