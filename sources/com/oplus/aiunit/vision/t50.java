package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class t50 extends Lambda implements Function0<String> {
    final /* synthetic */ int $code;
    final /* synthetic */ int $testCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t50(int i, int i2) {
        super(0);
        this.$code = i;
        this.$testCode = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getTestCode].requestPortraitArea:code->" + this.$code + ",testPortraitCode->" + this.$testCode;
    }
}
