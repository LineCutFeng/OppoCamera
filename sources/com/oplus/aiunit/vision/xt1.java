package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseQualityScanner.kt */
/* loaded from: classes9.dex */
public final class xt1 extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xt1(qlc qlc) {
        super(0);
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "subScanMedia. Can't get thumbnail. filePath=" + hma.l(this.$item.w());
    }
}
