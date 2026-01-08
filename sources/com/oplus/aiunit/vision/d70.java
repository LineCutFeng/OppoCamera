package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingRequestObserver.kt */
/* loaded from: classes10.dex */
public final class d70 extends Lambda implements Function0<String> {
    final /* synthetic */ String $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d70(String str) {
        super(0);
        this.$key = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "effectValueObserver.onValueChanged, k = " + this.$key;
    }
}
