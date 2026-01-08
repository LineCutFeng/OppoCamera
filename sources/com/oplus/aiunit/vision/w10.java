package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class w10 extends Lambda implements Function0<String> {
    final /* synthetic */ odb $jsonEntry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w10(odb odb) {
        super(0);
        this.$jsonEntry = odb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[LoadAiFiltersTask] failed, aiFilterEntry null, remove id=" + this.$jsonEntry.b();
    }
}
