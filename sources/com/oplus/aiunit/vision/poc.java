package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTrashedAbnormalDataProcessor.kt */
/* loaded from: classes10.dex */
public final class poc extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Pair<Long, String>> $mediaIdToFilePathPairs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public poc(ArrayList<Pair<Long, String>> arrayList) {
        super(0);
        this.$mediaIdToFilePathPairs = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$mediaIdToFilePathPairs, new StringBuilder("deleteRedundantTrashedData mediaIdToFilePathPairs size = "));
    }
}
