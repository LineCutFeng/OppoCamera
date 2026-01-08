package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class p4h extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $nodeIndex;
    final /* synthetic */ List<gam> $timeNodes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p4h(List<gam> list, Ref.IntRef intRef) {
        super(0);
        this.$timeNodes = list;
        this.$nodeIndex = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("limitMediaItem. error. size=");
        nd5.a(this.$timeNodes, sb, ", nodeIndex=");
        sb.append(this.$nodeIndex.element);
        return sb.toString();
    }
}
