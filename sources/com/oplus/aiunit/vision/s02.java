package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class s02 extends Lambda implements Function0<String> {
    final /* synthetic */ String $cmd;
    final /* synthetic */ Integer $code;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s02(String str, Integer num) {
        super(0);
        this.$cmd = str;
        this.$code = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "handleResult, cmd = " + this.$cmd + ", code: " + this.$code;
    }
}
