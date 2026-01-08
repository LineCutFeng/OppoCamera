package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyBRComponent.kt */
/* loaded from: classes9.dex */
public final class twh extends Lambda implements Function0<String> {
    final /* synthetic */ String $configStr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public twh(String str) {
        super(0);
        this.$configStr = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "restore: err " + this.$configStr;
    }
}
