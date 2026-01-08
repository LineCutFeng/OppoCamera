package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sc5;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeleteProcessor.kt */
/* loaded from: classes9.dex */
public final class tc5 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, sc5.a> $deleteDatas;
    final /* synthetic */ Set<Long> $safeBoxMediaIds;
    final /* synthetic */ Set<Long> $survivalShortMediaIds;
    final /* synthetic */ Set<Long> $unmountMediaIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tc5(Map<String, sc5.a> map, Set<Long> set, Set<Long> set2, Set<Long> set3) {
        super(0);
        this.$deleteDatas = map;
        this.$safeBoxMediaIds = set;
        this.$survivalShortMediaIds = set2;
        this.$unmountMediaIds = set3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("delete, group skipCount:");
        q62.b(this.$deleteDatas, sb, ", safeBoxCount:");
        sb.append(this.$safeBoxMediaIds.size());
        sb.append(", survivalShortCount:");
        sb.append(this.$survivalShortMediaIds.size());
        sb.append(", unmountCount:");
        sb.append(this.$unmountMediaIds.size());
        return sb.toString();
    }
}
