package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class d43 extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $removeStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d43(Boolean bool) {
        super(0);
        this.$removeStatus = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scanData, model change need clear db. removeStatus: " + this.$removeStatus;
    }
}
