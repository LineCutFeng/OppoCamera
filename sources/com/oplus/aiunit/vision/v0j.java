package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class v0j extends Lambda implements Function0<String> {
    final /* synthetic */ szi $typeButton;
    final /* synthetic */ String $typeButtonId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v0j(String str, szi szi) {
        super(0);
        this.$typeButtonId = str;
        this.$typeButton = szi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkStyleDataAllDownloaded, typeButtonId:");
        sb.append(this.$typeButtonId);
        sb.append(", fontFilepath:");
        return vdo.a(sb, this.$typeButton.m, ", not all downloaded");
    }
}
