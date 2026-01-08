package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class s2 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<y15, List<y15>> $infoListMap;
    final /* synthetic */ boolean $isInsert;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<com.oplus.aiunit.vision.y15, ? extends java.util.List<? extends com.oplus.aiunit.vision.y15>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s2(Map<y15, ? extends List<? extends y15>> map, boolean z) {
        super(0);
        this.$infoListMap = map;
        this.$isInsert = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("startOptimizeAsync, info size: ");
        q62.b(this.$infoListMap, sb, ", isInsert: ");
        sb.append(this.$isInsert);
        return sb.toString();
    }
}
