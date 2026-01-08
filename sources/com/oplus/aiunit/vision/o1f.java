package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupBRComponent.kt */
/* loaded from: classes9.dex */
public final class o1f extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o1f(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "queryExitMaxGroupId,  Exception = " + this.$it;
    }
}
