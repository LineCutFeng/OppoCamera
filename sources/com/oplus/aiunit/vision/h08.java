package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterSection.kt */
/* loaded from: classes10.dex */
public final class h08 extends Lambda implements Function0<String> {
    final /* synthetic */ z08 $uiBean;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h08(z08 z08) {
        super(0);
        this.$uiBean = z08;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onRecoverByRecord] uiBean: " + this.$uiBean;
    }
}
