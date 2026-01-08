package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.ICacheable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheRouter.kt */
/* loaded from: classes9.dex */
public final class jv2 extends Lambda implements Function0<String> {
    final /* synthetic */ ICacheable $content;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jv2(ICacheable iCacheable) {
        super(0);
        this.$content = iCacheable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "putContent, supportCache: " + this.$content.getSupportCache() + ", do nothing";
    }
}
