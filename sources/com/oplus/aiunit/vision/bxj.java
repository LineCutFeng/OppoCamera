package com.oplus.aiunit.vision;

import com.cv.imageapi.model.ImageInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorPickedEngine.kt */
/* loaded from: classes9.dex */
public final class bxj extends Lambda implements Function0<String> {
    final /* synthetic */ List<List<Float>> $clusterScore;
    final /* synthetic */ List<List<String>> $clusters;
    final /* synthetic */ HashMap<String, ImageInfo> $imgInfoMap;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends java.util.List<java.lang.String>> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends java.util.List<java.lang.Float>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bxj(HashMap<String, ImageInfo> hashMap, List<? extends List<String>> list, List<? extends List<Float>> list2) {
        super(0);
        this.$imgInfoMap = hashMap;
        this.$clusters = list;
        this.$clusterScore = list2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("contentFilter. Input illegal. imgSize=");
        sb.append(this.$imgInfoMap.size());
        sb.append(", clusters=");
        nd5.a(this.$clusters, sb, ", clusterScore=");
        return dic.a(this.$clusterScore, sb);
    }
}
