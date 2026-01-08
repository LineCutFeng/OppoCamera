package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class s0j extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $e;
    final /* synthetic */ p2j $styleEntity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s0j(p2j p2j, Throwable th) {
        super(0);
        this.$styleEntity = p2j;
        this.$e = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("checkStyleJsonResourceIsValid, styleId:");
        sb.append(this.$styleEntity.f8324a);
        sb.append(", error:");
        return hb5.b(this.$e, sb);
    }
}
