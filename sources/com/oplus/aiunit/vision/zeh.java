package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiCacheService.kt */
/* loaded from: classes8.dex */
public final class zeh extends Lambda implements Function0<String> {
    final /* synthetic */ StringBuilder $whereBuilder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zeh(StringBuilder sb) {
        super(0);
        this.$whereBuilder = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "collectUnresolvedPoiGps. where: " + ((Object) this.$whereBuilder);
    }
}
