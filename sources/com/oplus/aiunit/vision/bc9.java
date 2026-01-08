package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoFileOperator.kt */
/* loaded from: classes9.dex */
public final class bc9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $state;
    final /* synthetic */ int $version;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bc9(int i, int i2) {
        super(0);
        this.$state = i;
        this.$version = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseLegacyOptimizationState] state= " + this.$state + ", version=" + this.$version;
    }
}
