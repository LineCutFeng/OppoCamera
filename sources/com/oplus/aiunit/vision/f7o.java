package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.xqip.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class f7o extends Lambda implements Function0<String> {
    final /* synthetic */ int $dataBlockCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f7o(int i) {
        super(0);
        this.$dataBlockCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("buildXqipMemCache stop loading: dataBlockCount=");
        sb.append(this.$dataBlockCount);
        sb.append(", threshold=");
        int i = d.f;
        sb.append(d.f);
        return sb.toString();
    }
}
