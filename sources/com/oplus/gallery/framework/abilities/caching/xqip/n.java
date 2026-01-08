package com.oplus.gallery.framework.abilities.caching.xqip;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class n extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadMediaItems fail, error=" + this.$it;
    }
}
