package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareHelper.kt */
/* loaded from: classes8.dex */
public final class m7k extends Lambda implements Function0<String> {
    final /* synthetic */ cpj $securityShareHelper;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m7k(cpj cpj) {
        super(0);
        this.$securityShareHelper = cpj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[downloadOrigAndShare] Config [isEraseLocationInfo = ");
        sb.append(this.$securityShareHelper.e);
        sb.append(" , isEraseShotInfo = ");
        sb.append(this.$securityShareHelper.f);
        sb.append(" , isNeedConvertImage = ");
        sb.append(this.$securityShareHelper.g);
        sb.append(" , isNeedConvertVideo = ");
        return lg2.c(sb, this.$securityShareHelper.h, ']');
    }
}
