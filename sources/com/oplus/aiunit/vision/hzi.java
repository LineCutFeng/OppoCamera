package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestoreTask.kt */
/* loaded from: classes9.dex */
public final class hzi extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hzi(int i) {
        super(0);
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("restoreBaseFile, cancel call, current is "), this.$index, ", return");
    }
}
