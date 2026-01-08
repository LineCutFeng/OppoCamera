package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiReadUtil.kt */
/* loaded from: classes10.dex */
public final class oc extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isDomestic;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oc(boolean z) {
        super(0);
        this.$isDomestic = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.$isDomestic ? "2268" : "50065";
    }
}
