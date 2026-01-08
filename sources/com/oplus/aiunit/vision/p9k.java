package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareUtils.kt */
/* loaded from: classes8.dex */
public final class p9k extends Lambda implements Function0<String> {
    final /* synthetic */ int $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p9k(int i) {
        super(0);
        this.$size = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateShareIntentContents. size: " + this.$size;
    }
}
