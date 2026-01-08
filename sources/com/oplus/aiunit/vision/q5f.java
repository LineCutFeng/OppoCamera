package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class q5f extends Lambda implements Function0<String> {
    final /* synthetic */ Map<Integer, List<v3f>> $map;
    final /* synthetic */ Ref.LongRef $time;
    final /* synthetic */ List<v3f> $updateClusterList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q5f(Map<Integer, List<v3f>> map, List<v3f> list, Ref.LongRef longRef) {
        super(0);
        this.$map = map;
        this.$updateClusterList = list;
        this.$time = longRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateDefaultCover, map size:");
        q62.b(this.$map, sb, ", update list size:");
        nd5.a(this.$updateClusterList, sb, ", cost:");
        long j = this.$time.element;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
