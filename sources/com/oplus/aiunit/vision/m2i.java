package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyStatementContentFragment.kt */
/* loaded from: classes8.dex */
public final class m2i extends Lambda implements Function0<String> {
    final /* synthetic */ int $confirmLineCount;
    final /* synthetic */ int $exitLineCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m2i(int i, int i2) {
        super(0);
        this.$confirmLineCount = i;
        this.$exitLineCount = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "measureHeight return equal confirmLineCount:" + this.$confirmLineCount + " exitLineCount:" + this.$exitLineCount;
    }
}
