package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuExecutor.kt */
/* loaded from: classes8.dex */
public final class j9g extends Lambda implements Function0<String> {
    final /* synthetic */ int $requestCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j9g(int i) {
        super(0);
        this.$requestCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleResult] action: " + this.$requestCode;
    }
}
