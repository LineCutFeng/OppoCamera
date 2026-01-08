package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceRequestObserver.kt */
/* loaded from: classes10.dex */
public final class fva extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $code;
    final /* synthetic */ String $msg;
    final /* synthetic */ Integer $specifyCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fva(Integer num, Integer num2, String str) {
        super(0);
        this.$code = num;
        this.$specifyCode = num2;
        this.$msg = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[assembleResult] code:" + this.$code + ", specifyCode:" + this.$specifyCode + ", msg:" + this.$msg;
    }
}
