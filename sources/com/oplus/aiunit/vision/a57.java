package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class a57 extends Lambda implements Function0<String> {
    final /* synthetic */ String $key;
    final /* synthetic */ Object $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a57(String str, Object obj) {
        super(0);
        this.$key = str;
        this.$value = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestEliminate] recognizeLayerObserver, onValueChanged: " + this.$key + ", " + this.$value;
    }
}
