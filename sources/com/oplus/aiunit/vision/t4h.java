package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class t4h extends Lambda implements Function0<String> {
    final /* synthetic */ List<gam> $nodes;
    final /* synthetic */ List<gam> $resultList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t4h(List<gam> list, List<gam> list2) {
        super(0);
        this.$nodes = list;
        this.$resultList = list2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("mergeNodesSecondTime. Node size changed. ");
        nd5.a(this.$nodes, sb, "->");
        return dic.a(this.$resultList, sb);
    }
}
