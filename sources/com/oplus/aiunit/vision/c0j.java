package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class c0j extends Lambda implements Function0<String> {
    final /* synthetic */ f3j $buttonTransFileEntity;
    final /* synthetic */ String $greetingButtonTextId;
    final /* synthetic */ t1j $greetingMetadata;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c0j(t1j t1j, String str, f3j f3j) {
        super(0);
        this.$greetingMetadata = t1j;
        this.$greetingButtonTextId = str;
        this.$buttonTransFileEntity = f3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkGreetingDataAllDownloaded, greetingId:");
        sb.append(this.$greetingMetadata.c());
        sb.append(", buttonTextId:");
        sb.append(this.$greetingButtonTextId);
        sb.append(", buttonTransFilePath:");
        return vdo.a(sb, this.$buttonTransFileEntity.f, " file not exists");
    }
}
