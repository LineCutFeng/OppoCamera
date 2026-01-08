package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class b4 extends Lambda implements Function0<String> {
    final /* synthetic */ List<w15> $updateResultList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b4(List<w15> list) {
        super(0);
        this.$updateResultList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$updateResultList, new StringBuilder("updateOrInsertFaces, update: "));
    }
}
