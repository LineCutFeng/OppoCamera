package com.oplus.aiunit.vision;

import com.oplus.interconnect.share.sdk.data.SharedData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareUtils.kt */
/* loaded from: classes8.dex */
public final class g9k extends Lambda implements Function0<String> {
    final /* synthetic */ SharedData $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g9k(SharedData sharedData) {
        super(0);
        this.$it = sharedData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[buildShareData] shareData = " + this.$it;
    }
}
