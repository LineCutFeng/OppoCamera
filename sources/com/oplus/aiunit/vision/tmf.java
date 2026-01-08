package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetails.kt */
/* loaded from: classes7.dex */
public final class tmf extends Lambda implements Function0<String> {
    final /* synthetic */ Double $fovFocalLengthValue;
    final /* synthetic */ xmf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tmf(xmf xmf, Double d) {
        super(0);
        this.this$0 = xmf;
        this.$fovFocalLengthValue = d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getItemActualFocalLength  path: " + this.this$0.e.b + ", error: " + this.$fovFocalLengthValue;
    }
}
