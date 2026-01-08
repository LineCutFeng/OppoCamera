package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class svf extends Lambda implements Function0<Unit> {
    final /* synthetic */ Set<Long> $enableActions;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public svf(Set<Long> set) {
        super(0);
        this.$enableActions = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$enableActions.add(4398046511104L);
    }
}
