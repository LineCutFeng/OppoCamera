package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureManager.kt */
/* loaded from: classes8.dex */
public final class ir7 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ir7(boolean z) {
        super(0);
        this.$it = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[trySaveThumbnail] save bitmap to caching isSaveSuccessful=" + this.$it;
    }
}
