package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class gii extends Lambda implements Function0<String> {
    final /* synthetic */ int $data;
    final /* synthetic */ int $oldData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gii(int i, int i2) {
        super(0);
        this.$data = i;
        this.$oldData = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[printData]: data:" + this.$data + ", oldData:" + this.$oldData;
    }
}
