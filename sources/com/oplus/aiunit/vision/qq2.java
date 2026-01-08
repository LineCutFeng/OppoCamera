package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final class qq2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $pagerHeight;
    final /* synthetic */ int $pagerWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qq2(int i, int i2) {
        super(0);
        this.$pagerWidth = i;
        this.$pagerHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setUpPhotoPagerSize] Skip set up photo pager size , cause width = " + this.$pagerWidth + " , height = " + this.$pagerHeight;
    }
}
