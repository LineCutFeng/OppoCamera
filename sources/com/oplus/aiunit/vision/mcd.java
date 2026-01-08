package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiModalScanner.kt */
/* loaded from: classes9.dex */
public final class mcd extends Lambda implements Function0<String> {
    final /* synthetic */ xbd $info;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mcd(xbd xbd) {
        super(0);
        this.$info = xbd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "convertImageToVector fail, id:" + this.$info.f2950a;
    }
}
