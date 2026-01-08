package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class t33 extends Lambda implements Function0<String> {
    final /* synthetic */ d13 $info;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t33(d13 d13) {
        super(0);
        this.$info = d13;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "convertImageToVector fail, id:" + this.$info.f2950a;
    }
}
