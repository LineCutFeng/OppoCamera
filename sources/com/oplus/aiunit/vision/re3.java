package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudConfigUtils.kt */
/* loaded from: classes9.dex */
public final class re3 extends Lambda implements Function0<String> {
    final /* synthetic */ String $url;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public re3(String str) {
        super(0);
        this.$url = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("isAllowedToDisplay, url="), this.$url, " not enable");
    }
}
