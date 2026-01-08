package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class x33 extends Lambda implements Function0<String> {
    final /* synthetic */ r3j<String[]> $content;
    final /* synthetic */ d13 $info;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x33(d13 d13, r3j<String[]> r3j) {
        super(0);
        this.$info = d13;
        this.$content = r3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "doProcessCaption, save state, id:" + this.$info.f2950a + ", code:" + this.$content.f9264a + ", msg:" + this.$content.b;
    }
}
