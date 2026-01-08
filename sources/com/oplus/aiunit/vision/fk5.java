package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DirectoryTrashedAbnormalProcessor.kt */
/* loaded from: classes10.dex */
public final class fk5 extends Lambda implements Function0<String> {
    final /* synthetic */ jk $abnormalRecycleData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fk5(jk jkVar) {
        super(0);
        this.$abnormalRecycleData = jkVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "classifyAbnormalDataRecycleData, abnormalRecycleData = " + this.$abnormalRecycleData;
    }
}
