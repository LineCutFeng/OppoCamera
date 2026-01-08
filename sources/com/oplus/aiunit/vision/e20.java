package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class e20 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<Integer, odb> $existedEntryMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e20(Map<Integer, odb> map) {
        super(0);
        this.$existedEntryMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(this.$existedEntryMap, new StringBuilder("[writeInnerStyleConfig]: existedSize->"));
    }
}
