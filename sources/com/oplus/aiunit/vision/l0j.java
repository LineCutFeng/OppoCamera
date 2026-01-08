package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class l0j extends Lambda implements Function0<String> {
    final /* synthetic */ String $styleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l0j(String str) {
        super(0);
        this.$styleId = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("checkStyleDataAllDownloaded, styleId:"), this.$styleId, ", jsonMd5 not match");
    }
}
