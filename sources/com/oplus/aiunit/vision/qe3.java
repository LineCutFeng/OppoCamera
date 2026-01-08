package com.oplus.aiunit.vision;

import com.oplus.cloudkitlib.metadata.CloudConfigResponseData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudConfigUtils.kt */
/* loaded from: classes9.dex */
public final class qe3 extends Lambda implements Function0<String> {
    final /* synthetic */ CloudConfigResponseData.ConfigData $configData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qe3(CloudConfigResponseData.ConfigData configData) {
        super(0);
        this.$configData = configData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isAllowedToDisplay, configData=" + this.$configData;
    }
}
