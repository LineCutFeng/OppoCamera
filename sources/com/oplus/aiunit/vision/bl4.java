package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorSpaceHelper.kt */
/* loaded from: classes8.dex */
public final class bl4 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $currentState;
    final /* synthetic */ String $key;
    final /* synthetic */ Boolean $lastState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bl4(String str, Boolean bool, boolean z) {
        super(0);
        this.$key = str;
        this.$lastState = bool;
        this.$currentState = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkColorChanged, key=" + this.$key + ", lastState=" + this.$lastState + ", currentState=" + this.$currentState;
    }
}
