package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class v2 extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;
    final /* synthetic */ Map<w15, List<w15>> $verifiedFacesMap;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Map<com.oplus.aiunit.vision.w15, ? extends java.util.List<com.oplus.aiunit.vision.w15>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v2(long j, Map<w15, ? extends List<w15>> map) {
        super(0);
        this.$it = j;
        this.$verifiedFacesMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[BestTakeTimeCosting] batchCropAndCache, decode and crop cost time:");
        sb.append(this.$it);
        sb.append(" , verifiedFacesMap's size = ");
        return nl.c(this.$verifiedFacesMap, sb);
    }
}
