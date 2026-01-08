package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextVM.kt */
/* loaded from: classes10.dex */
public final class qyl extends Lambda implements Function0<String> {
    final /* synthetic */ dyl $uiBean;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qyl(dyl dyl) {
        super(0);
        this.$uiBean = dyl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyInitData] uiBean: " + this.$uiBean;
    }
}
