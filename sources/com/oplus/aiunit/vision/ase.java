package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ParameterAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class ase extends Lambda implements Function0<String> {
    final /* synthetic */ oz1[] $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ase(oz1[] oz1Arr) {
        super(0);
        this.$it = oz1Arr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "validateNewProjectAndInsert, " + oz1.b(this.$it);
    }
}
