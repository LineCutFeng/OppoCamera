package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoaderRequestHandler.kt */
/* loaded from: classes9.dex */
public final class ftb extends Lambda implements Function0<String> {
    final /* synthetic */ long $cacheVersion;
    final /* synthetic */ long $currVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ftb(long j, long j2) {
        super(0);
        this.$cacheVersion = j;
        this.$currVersion = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[clearCacheIfNeed] version upgrade , clear cache mgr , cacheVersion : " + this.$cacheVersion + " , currVersion : " + this.$currVersion;
    }
}
