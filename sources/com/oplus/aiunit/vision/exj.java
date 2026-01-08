package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorPickedEngine.kt */
/* loaded from: classes9.dex */
public final class exj extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<kv1> $labelInfoList;
    final /* synthetic */ List<qlc> $mediaItems;
    final /* synthetic */ Map<String, Float> $scoreMap;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public exj(List<? extends qlc> list, Map<String, Float> map, ArrayList<kv1> arrayList) {
        super(0);
        this.$mediaItems = list;
        this.$scoreMap = map;
        this.$labelInfoList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getImageInfo. No valid image info. itemSize=");
        nd5.a(this.$mediaItems, sb, ", scoreSize=");
        q62.b(this.$scoreMap, sb, ", labelSize=");
        return z53.b(this.$labelInfoList, sb);
    }
}
