package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OtherSystemStorage.kt */
/* loaded from: classes9.dex */
public final class mle extends Lambda implements Function0<String> {
    final /* synthetic */ String $cloudConfigStr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mle(String str) {
        super(0);
        this.$cloudConfigStr = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getCloudConfigs] string_devices_support_hassel_edit form cloud is " + this.$cloudConfigStr;
    }
}
