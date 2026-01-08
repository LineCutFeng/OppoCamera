package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: DelayRecycleScanner.kt */
/* loaded from: classes9.dex */
public final class oc5 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Long> $queryResultList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oc5(ArrayList<Long> arrayList) {
        super(0);
        this.$queryResultList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return StringsKt.trimIndent("\n                [queryForDelayRecycleInGalleryDb]\n                queryResultList: " + CollectionsKt___CollectionsKt.joinToString$default(this.$queryResultList, null, "[", "]", 0, null, null, 57, null) + "\n            ");
    }
}
