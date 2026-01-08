package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class q66 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ boolean $success;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q66(int i, boolean z) {
        super(0);
        this.$index = i;
        this.$success = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "remove title. position is " + this.$index + ", success=" + this.$success;
    }
}
