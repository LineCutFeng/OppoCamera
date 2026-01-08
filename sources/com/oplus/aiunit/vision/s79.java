package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GooglePassScanAbility.kt */
/* loaded from: classes9.dex */
public final class s79 extends Lambda implements Function0<String> {
    final /* synthetic */ c89 $googlePassScanInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s79(c89 c89) {
        super(0);
        this.$googlePassScanInfo = c89;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[detect] cache:" + this.$googlePassScanInfo;
    }
}
