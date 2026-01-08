package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class poi extends Lambda implements Function0<String> {
    final /* synthetic */ int $localSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public poi(int i) {
        super(0);
        this.$localSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[deleteCShotFileFromLocalMedia]: delete gallery redundant cshotId record, localSize:" + this.$localSize;
    }
}
