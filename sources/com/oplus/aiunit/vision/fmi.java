package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleUpgrade.kt */
/* loaded from: classes10.dex */
public final class fmi extends Lambda implements Function0<String> {
    final /* synthetic */ oz1[] $mediaResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fmi(oz1[] oz1Arr) {
        super(0);
        this.$mediaResult = oz1Arr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("execUpdateLocalRecycleData  mediaResult.size = "), this.$mediaResult.length, ' ');
    }
}
