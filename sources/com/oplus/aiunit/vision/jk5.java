package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DirectoryTrashedAbnormalProcessor.kt */
/* loaded from: classes10.dex */
public final class jk5 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, String> $filePathToOriginalPathMap;
    final /* synthetic */ Ref.IntRef $restoreCount;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jk5(Ref.IntRef intRef, Map<String, String> map, long j) {
        super(0);
        this.$restoreCount = intRef;
        this.$filePathToOriginalPathMap = map;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("restoreDataInBD, restoreCount = ");
        sb.append(this.$restoreCount.element);
        sb.append(", expect count = ");
        q62.b(this.$filePathToOriginalPathMap, sb, "  cost = ");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
