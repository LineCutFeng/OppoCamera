package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class b0j extends Lambda implements Function0<String> {
    final /* synthetic */ f3j $buttonTransFileEntity;
    final /* synthetic */ q1j $greetingButton;
    final /* synthetic */ String $greetingButtonTextId;
    final /* synthetic */ t1j $greetingMetadata;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b0j(t1j t1j, String str, f3j f3j, q1j q1j) {
        super(0);
        this.$greetingMetadata = t1j;
        this.$greetingButtonTextId = str;
        this.$buttonTransFileEntity = f3j;
        this.$greetingButton = q1j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkGreetingDataAllDownloaded, greetingId:" + this.$greetingMetadata.c() + ", greetingButtonTextId:" + this.$greetingButtonTextId + ", md5 not match, local:" + this.$buttonTransFileEntity.e + ", remote:" + this.$greetingButton.b();
    }
}
