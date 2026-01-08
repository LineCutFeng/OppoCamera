package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class b1j extends Lambda implements Function0<String> {
    final /* synthetic */ String $textId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b1j(String str) {
        super(0);
        this.$textId = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearRedundantMultiLangData, textId:" + this.$textId;
    }
}
