package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class r27 extends Lambda implements Function0<String> {
    final /* synthetic */ w37 $status;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r27(w37 w37) {
        super(0);
        this.$status = w37;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateMagicEliminateState] magic eliminate not support this state:" + this.$status.f11539a;
    }
}
