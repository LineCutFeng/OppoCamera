package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class w27 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Integer> $existPasserbyLayerIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w27(List<Integer> list) {
        super(0);
        this.$existPasserbyLayerIds = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updatePasserbyEliminateEffect existPasserbyLayerIds:" + this.$existPasserbyLayerIds;
    }
}
