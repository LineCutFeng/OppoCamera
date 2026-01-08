package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSwitchHelper.kt */
/* loaded from: classes8.dex */
public final class q0h extends Lambda implements Function0<String> {
    final /* synthetic */ String $methodTag;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q0h(String str) {
        super(0);
        this.$methodTag = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[getCloudConfigs] "), this.$methodTag, " form cloud is empty");
    }
}
