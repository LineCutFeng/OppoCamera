package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxDispensersImpl.kt */
/* loaded from: classes8.dex */
public final class ih9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $strId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ih9(String str) {
        super(0);
        this.$strId = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lda.b("[recycleHwBuffer] id=", this.$strId);
    }
}
