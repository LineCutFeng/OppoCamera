package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageEditorTransition.kt */
/* loaded from: classes10.dex */
public final class yq9 extends Lambda implements Function0<String> {
    final /* synthetic */ xq9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yq9(xq9 xq9) {
        super(0);
        this.this$0 = xq9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return c21.b(new StringBuilder("[enableHdr]. isHdrImageEnabled: "), this.this$0.g, " --> true");
    }
}
