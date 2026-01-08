package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class c1j extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $file;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c1j(tt7 tt7) {
        super(0);
        this.$file = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantOtherFile, file:" + this.$file.f();
    }
}
