package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class fx4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<z3j, Unit> $handleResult;
    final /* synthetic */ z3j $resultEntry;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.z3j, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fx4(z3j z3j, Function1<? super z3j, Unit> function1) {
        super(0);
        this.$resultEntry = z3j;
        this.$handleResult = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        z3j z3j = this.$resultEntry;
        if (z3j != null) {
            this.$handleResult.invoke(z3j);
        }
    }
}
