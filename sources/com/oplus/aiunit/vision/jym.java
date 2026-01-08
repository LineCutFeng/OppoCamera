package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class jym extends Lambda implements Function0<String> {
    final /* synthetic */ int $mediaType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jym(int i) {
        super(0);
        this.$mediaType = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("loadLocalMediaItems, mediaType:"), this.$mediaType, " invalid ");
    }
}
