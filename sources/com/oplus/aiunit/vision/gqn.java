package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkDownloadAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class gqn extends Lambda implements Function0<String> {
    final /* synthetic */ z2j $responseData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gqn(z2j z2j) {
        super(0);
        this.$responseData = z2j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        List<m3j> a2;
        StringBuilder sb = new StringBuilder("[onSuccess] list size=");
        z2j z2j = this.$responseData;
        sb.append((z2j == null || (a2 = z2j.a()) == null) ? null : Integer.valueOf(a2.size()));
        return sb.toString();
    }
}
