package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGooglePassScanActionRule.kt */
/* loaded from: classes8.dex */
public final class tag extends Lambda implements Function0<String> {
    final /* synthetic */ String $clickType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tag(String str) {
        super(0);
        this.$clickType = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[trackClickEvent] clickType:" + this.$clickType;
    }
}
