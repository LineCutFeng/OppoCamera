package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DelayRecycleScanner.kt */
/* loaded from: classes9.dex */
public final class nc5 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<Long> $queryResultList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nc5(ArrayList<Long> arrayList) {
        super(0);
        this.$queryResultList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$queryResultList, new StringBuilder("[queryAllCshotDataByCshotId] queryResultList size="));
    }
}
