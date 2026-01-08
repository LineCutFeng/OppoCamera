package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DTTravelApi.kt */
/* loaded from: classes9.dex */
public final class b35 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, List<Pair<Long, Long>>> $mapData;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<java.lang.String, ? extends java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b35(Map<String, ? extends List<Pair<Long, Long>>> map) {
        super(0);
        this.$mapData = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getLocationData, map size:");
        q62.b(this.$mapData, sb, ", mapList:");
        sb.append(this.$mapData);
        return sb.toString();
    }
}
