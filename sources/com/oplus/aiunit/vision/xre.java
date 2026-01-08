package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ParameterAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class xre extends Lambda implements Function0<String> {
    final /* synthetic */ Map<Integer, String> $idDataMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xre(Map<Integer, String> map) {
        super(0);
        this.$idDataMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(this.$idDataMap, new StringBuilder("checkAndInsertNewProject, idDataMap="));
    }
}
