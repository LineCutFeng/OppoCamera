package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class n4f extends Lambda implements Function0<String> {
    final /* synthetic */ long $currentTime;
    final /* synthetic */ qlc $item;
    final /* synthetic */ List<g4f> $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n4f(long j, List<g4f> list, qlc qlc) {
        super(0);
        this.$currentTime = j;
        this.$this_apply = list;
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getPetCluster,  detect video cost:");
        long j = this.$currentTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, "ms, result:");
        nd5.a(this.$this_apply, sb, ", data:");
        sb.append(hma.l(((lxb) this.$item).w()));
        return sb.toString();
    }
}
