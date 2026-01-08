package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorSelectDBOperation.kt */
/* loaded from: classes9.dex */
public final class oxj extends Lambda implements Function0<String> {
    final /* synthetic */ List<ywj> $insertList;
    final /* synthetic */ List<x2b> $operations;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oxj(List<x2b> list, List<ywj> list2, long j) {
        super(0);
        this.$operations = list;
        this.$insertList = list2;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("insertSeniorMediaItem. operationSize=");
        nd5.a(this.$operations, sb, ", insertSize=");
        nd5.a(this.$insertList, sb, ", costTime=");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, " ms");
    }
}
