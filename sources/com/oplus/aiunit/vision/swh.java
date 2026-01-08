package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyBRComponent.kt */
/* loaded from: classes9.dex */
public final class swh extends Lambda implements Function0<String> {
    final /* synthetic */ String $jsonObject;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public swh(String str) {
        super(0);
        this.$jsonObject = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getBackConfig: " + this.$jsonObject;
    }
}
