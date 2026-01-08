package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class nrm extends Lambda implements Function0<String> {
    final /* synthetic */ String $targetName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nrm(String str) {
        super(0);
        this.$targetName = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return if3.a("[mapDirectionTo", this.$targetName, "] TransformBuffer not found, can't map coordinate, will bypass mapping");
    }
}
