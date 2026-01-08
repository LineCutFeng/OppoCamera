package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CropImageFragment.kt */
/* loaded from: classes10.dex */
public final class py4 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public py4(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveComplete] set result failed: " + this.$it;
    }
}
