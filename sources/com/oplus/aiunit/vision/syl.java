package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextVM.kt */
/* loaded from: classes10.dex */
public final class syl extends Lambda implements Function0<String> {
    final /* synthetic */ dyl $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public syl(dyl dyl) {
        super(0);
        this.$arg = dyl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[textUiBeanReq] do nothing. id: " + this.$arg.f3477a;
    }
}
