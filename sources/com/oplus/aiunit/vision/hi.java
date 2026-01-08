package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.DetectData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIUnitDetectDataHandler.kt */
/* loaded from: classes9.dex */
public final class hi extends Lambda implements Function0<String> {
    final /* synthetic */ DetectData $data;
    final /* synthetic */ boolean $isSupport;
    final /* synthetic */ boolean $localSupport;
    final /* synthetic */ ii this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hi(ii iiVar, boolean z, DetectData detectData, boolean z2) {
        super(0);
        this.this$0 = iiVar;
        this.$isSupport = z;
        this.$data = detectData;
        this.$localSupport = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[write] config:" + this.this$0.f3256a + ", support:" + this.$isSupport + ", data.isSupport:" + this.$data.isSupport() + ", localSupport:" + this.$localSupport;
    }
}
