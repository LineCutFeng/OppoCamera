package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTrashedAbnormalDataProcessor.kt */
/* loaded from: classes10.dex */
public final class uoc extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Pair<Long, String>> $mediaIdToFilePathPairs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uoc(ArrayList<Pair<Long, String>> arrayList) {
        super(0);
        this.$mediaIdToFilePathPairs = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$mediaIdToFilePathPairs, new StringBuilder("getRecycledMediaIdToFilePathPairs mediaList.size = "));
    }
}
