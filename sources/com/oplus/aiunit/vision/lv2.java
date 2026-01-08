package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.ICacheable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheRouter.kt */
/* loaded from: classes9.dex */
public final class lv2 extends Lambda implements Function0<String> {
    final /* synthetic */ ICacheable $content;
    final /* synthetic */ String $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lv2(String str, ICacheable iCacheable) {
        super(0);
        this.$key = str;
        this.$content = iCacheable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "putDiskContent, content(" + this.$key + "):" + this.$content;
    }
}
