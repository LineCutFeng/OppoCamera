package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class roi extends Lambda implements Function0<String> {
    final /* synthetic */ int $delSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public roi(int i) {
        super(0);
        this.$delSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[deleteCShotFileFromLocalMedia]: delete local redundant record, delSize:" + this.$delSize;
    }
}
