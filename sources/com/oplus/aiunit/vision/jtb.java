package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoaderRequestHandler.kt */
/* loaded from: classes9.dex */
public final class jtb extends Lambda implements Function0<String> {
    final /* synthetic */ z55<Object> $cachedSnapshot;
    final /* synthetic */ long $currVersion;
    final /* synthetic */ zsb<Object, Object> $loadRequest;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jtb(zsb<Object, Object> zsb, z55<Object> z55, long j) {
        super(0);
        this.$loadRequest = zsb;
        this.$cachedSnapshot = z55;
        this.$currVersion = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[preloadSnapshot] data loaded : ");
        sb.append(this.$loadRequest.i);
        sb.append(" , cache version : ");
        z55<Object> z55 = this.$cachedSnapshot;
        sb.append(z55 != null ? Long.valueOf(z55.f12846a) : null);
        sb.append(" , current version : ");
        sb.append(this.$currVersion);
        return sb.toString();
    }
}
