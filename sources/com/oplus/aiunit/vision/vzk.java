package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SolutionDecoder.kt */
/* loaded from: classes8.dex */
public final class vzk extends Lambda implements Function0<String> {
    final /* synthetic */ kte $records;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vzk(kte kte) {
        super(0);
        this.$records = kte;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return if3.a("Solution(", this.$records.c.f2170a, ") file might be broken, Component is outside of a Entity");
    }
}
