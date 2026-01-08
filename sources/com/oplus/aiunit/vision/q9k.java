package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareUtils.kt */
/* loaded from: classes8.dex */
public final class q9k extends Lambda implements Function0<String> {
    final /* synthetic */ List<String> $newList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q9k(List<String> list) {
        super(0);
        this.$newList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePinnedData,newPinList = " + this.$newList;
    }
}
