package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetClusterApi.kt */
/* loaded from: classes9.dex */
public final class w3f extends Lambda implements Function0<String> {
    final /* synthetic */ List<g4f> $petInfoEntryList;
    final /* synthetic */ int[] $result;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w3f(List<g4f> list, int[] iArr, long j) {
        super(0);
        this.$petInfoEntryList = list;
        this.$result = iArr;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("cluster,  petInfoEntryList:");
        nd5.a(this.$petInfoEntryList, sb, ", result:");
        sb.append(this.$result.length);
        sb.append(", cost:");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
