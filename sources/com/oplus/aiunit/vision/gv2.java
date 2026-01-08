package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.ICacheable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheRouter.kt */
/* loaded from: classes9.dex */
public final class gv2 extends Lambda implements Function0<String> {
    final /* synthetic */ ICacheable $it;
    final /* synthetic */ String $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gv2(String str, ICacheable iCacheable) {
        super(0);
        this.$key = str;
        this.$it = iCacheable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getContent, disk content(" + this.$key + "): " + this.$it;
    }
}
