package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class a0j extends Lambda implements Function0<String> {
    final /* synthetic */ t1j $greetingMetadata;
    final /* synthetic */ f3j $greetingTransFileEntity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0j(t1j t1j, f3j f3j) {
        super(0);
        this.$greetingMetadata = t1j;
        this.$greetingTransFileEntity = f3j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkGreetingDataAllDownloaded, greetingId:");
        sb.append(this.$greetingMetadata.c());
        sb.append(", greetingTransFilePath:");
        return vdo.a(sb, this.$greetingTransFileEntity.f, " file not exists");
    }
}
