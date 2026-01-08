package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class iym extends Lambda implements Function0<String> {
    final /* synthetic */ int $mediaId;
    final /* synthetic */ fue $parent;
    final /* synthetic */ fue $path;
    final /* synthetic */ Map<Integer, a0n> $travelItemMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iym(int i, fue fue, fue fue2, Map<Integer, a0n> map) {
        super(0);
        this.$mediaId = i;
        this.$parent = fue;
        this.$path = fue2;
        this.$travelItemMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadLocalMediaItems, mediaId:" + this.$mediaId + ", parent:" + this.$parent + ", path:" + this.$path + ", travelItem:" + this.$travelItemMap.get(Integer.valueOf(this.$mediaId));
    }
}
