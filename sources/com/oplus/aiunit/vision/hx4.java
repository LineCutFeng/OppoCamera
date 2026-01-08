package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class hx4 extends Lambda implements Function0<String> {
    final /* synthetic */ List<gw9> $dataList;
    final /* synthetic */ int $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hx4(List<gw9> list, int i) {
        super(0);
        this.$dataList = list;
        this.$this_apply = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[handleCardCaseTypeIfNeedWithCopy], dataList.size: ");
        nd5.a(this.$dataList, sb, ", cardCaseType: ");
        sb.append(this.$this_apply);
        return sb.toString();
    }
}
