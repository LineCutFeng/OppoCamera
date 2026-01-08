package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class r4h extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $itemCountInCurrentNode;
    final /* synthetic */ Ref.IntRef $nodeIndex;
    final /* synthetic */ List<gam> $timeNodes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r4h(List<gam> list, Ref.IntRef intRef, Ref.IntRef intRef2) {
        super(0);
        this.$timeNodes = list;
        this.$nodeIndex = intRef;
        this.$itemCountInCurrentNode = intRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "limitMediaItem. day=" + this.$timeNodes.get(this.$nodeIndex.element).f4497a + ", nodeIndex=" + this.$nodeIndex.element + ", count=" + this.$itemCountInCurrentNode.element;
    }
}
