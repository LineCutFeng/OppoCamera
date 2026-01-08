package com.oplus.aiunit.vision;

import com.oplus.aiunit.open.aipets.AIPetsClient;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetClusterApi.kt */
/* loaded from: classes9.dex */
public final class x3f extends Lambda implements Function0<String> {
    final /* synthetic */ AIPetsClient $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x3f(AIPetsClient aIPetsClient) {
        super(0);
        this.$it = aIPetsClient;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getModelVersionName,  model version:" + this.$it.getModelVersionName() + ", version:" + this.$it.getPluginVersionName();
    }
}
