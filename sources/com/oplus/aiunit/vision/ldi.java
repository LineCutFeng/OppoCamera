package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuickLoadingHelper.kt */
/* loaded from: classes8.dex */
public final class ldi extends Lambda implements Function0<String> {
    final /* synthetic */ List<qlc> $mediaItemList;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ldi(List<? extends qlc> list) {
        super(0);
        this.$mediaItemList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[checkIfCShotHasQuick] mediaItemList = ");
        List<qlc> list = this.$mediaItemList;
        sb.append(list != null ? Integer.valueOf(list.size()) : null);
        return sb.toString();
    }
}
