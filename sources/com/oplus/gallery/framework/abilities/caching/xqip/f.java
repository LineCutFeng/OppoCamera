package com.oplus.gallery.framework.abilities.caching.xqip;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ XqipCacheDataLoader this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(XqipCacheDataLoader xqipCacheDataLoader) {
        super(0);
        this.this$0 = xqipCacheDataLoader;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onRunning loadType=" + this.this$0.n;
    }
}
