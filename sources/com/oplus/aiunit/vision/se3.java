package com.oplus.aiunit.vision;

import com.oplus.cloudkitlib.metadata.CloudConfigResponseData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudConfigUtils.kt */
/* loaded from: classes9.dex */
public final class se3 extends Lambda implements Function0<String> {
    final /* synthetic */ CloudConfigResponseData.ConfigData.a $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public se3(CloudConfigResponseData.ConfigData.a aVar) {
        super(0);
        this.$it = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isAllowedToDisplay, linkType=" + this.$it.d().b() + " not support";
    }
}
