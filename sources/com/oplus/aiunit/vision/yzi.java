package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class yzi extends Lambda implements Function0<String> {
    final /* synthetic */ q1j $greeting;
    final /* synthetic */ t1j $greetingMetadata;
    final /* synthetic */ String $greetingTextId;
    final /* synthetic */ f3j $greetingTransFileEntity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yzi(t1j t1j, String str, f3j f3j, q1j q1j) {
        super(0);
        this.$greetingMetadata = t1j;
        this.$greetingTextId = str;
        this.$greetingTransFileEntity = f3j;
        this.$greeting = q1j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkGreetingDataAllDownloaded, greetingId:");
        sb.append(this.$greetingMetadata.c());
        sb.append(", greetingLangTextId:");
        sb.append(this.$greetingTextId);
        sb.append(", md5 not match, local:");
        f3j f3j = this.$greetingTransFileEntity;
        sb.append(f3j != null ? f3j.e : null);
        sb.append(", remote:");
        sb.append(this.$greeting.b());
        return sb.toString();
    }
}
