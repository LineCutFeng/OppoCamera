package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.xqip.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class f8o extends Lambda implements Function0<String> {
    final /* synthetic */ int $dataBlockCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f8o(int i) {
        super(0);
        this.$dataBlockCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("buildXqipDiskCache stop loading: dataBlockCount=");
        sb.append(this.$dataBlockCount);
        sb.append(", threshold=");
        int i = a.b;
        sb.append(a.b);
        return sb.toString();
    }
}
