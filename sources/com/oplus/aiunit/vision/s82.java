package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurVM.kt */
/* loaded from: classes10.dex */
public final class s82 extends Lambda implements Function0<String> {
    final /* synthetic */ h82 $bean;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s82(h82 h82) {
        super(0);
        this.$bean = h82;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setDefaultValue] uiBean: " + this.$bean;
    }
}
