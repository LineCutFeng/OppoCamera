package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnglishLabelLocalParser.kt */
/* loaded from: classes8.dex */
public final class x87 extends Lambda implements Function0<String> {
    final /* synthetic */ int $resId;
    final /* synthetic */ y87 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x87(int i, y87 y87) {
        super(0);
        this.$resId = i;
        this.this$0 = y87;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getEnglishString resId:" + this.$resId + " error, englishContext:" + this.this$0.c;
    }
}
