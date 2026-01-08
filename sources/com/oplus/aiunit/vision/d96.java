package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingLogExt.kt */
/* loaded from: classes9.dex */
public final class d96 extends Lambda implements Function0<String> {
    final /* synthetic */ tkm $entry;
    final /* synthetic */ int $requestCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d96(tkm tkm, int i) {
        super(0);
        this.$entry = tkm;
        this.$requestCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.$entry.c + " start!! requestCode:" + this.$requestCode;
    }
}
