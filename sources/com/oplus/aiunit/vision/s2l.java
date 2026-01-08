package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpawnSystem.kt */
/* loaded from: classes8.dex */
public final class s2l extends Lambda implements Function0<String> {
    final /* synthetic */ szk $this_createScene;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s2l(szk szk) {
        super(0);
        this.$this_createScene = szk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return if3.a("[createScene] Scene has been created by Solution[id:", this.$this_createScene.getId(), "]");
    }
}
