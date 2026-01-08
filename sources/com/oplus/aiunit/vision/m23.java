package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class m23 extends Lambda implements Function0<String> {
    final /* synthetic */ String $querySql;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m23(String str) {
        super(0);
        this.$querySql = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getNeedDeleteData, sql:" + this.$querySql;
    }
}
