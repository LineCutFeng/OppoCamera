package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class v4g extends Lambda implements Function0<String> {
    final /* synthetic */ int $cacheSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v4g(int i) {
        super(0);
        this.$cacheSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[clearOliveVideoSupportCache] cleared "), this.$cacheSize, " cache entries");
    }
}
