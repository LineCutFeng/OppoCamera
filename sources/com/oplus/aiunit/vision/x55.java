package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataSessionManagerImpl.kt */
/* loaded from: classes9.dex */
public final class x55 extends Lambda implements Function0<String> {
    final /* synthetic */ c45<Object> $dataGateWay;
    final /* synthetic */ f45 $dataKey;
    final /* synthetic */ p55<Object> $dataSession;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x55(f45 f45, c45<Object> c45, p55<Object> p55) {
        super(0);
        this.$dataKey = f45;
        this.$dataGateWay = c45;
        this.$dataSession = p55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createSession] created data session succeeded, dataKey:" + this.$dataKey + ", dataGateWay:" + this.$dataGateWay + ", dataSession:" + this.$dataSession;
    }
}
