package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final class sq2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $curItemPageWidth;
    final /* synthetic */ int $pagerHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sq2(int i, int i2) {
        super(0);
        this.$curItemPageWidth = i;
        this.$pagerHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setUpPhotoPagerSize] set up page width = ");
        sb.append(this.$curItemPageWidth);
        sb.append(" , height = ");
        return kj1.a(sb, this.$pagerHeight, ' ');
    }
}
