package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScreenNailCache.kt */
/* loaded from: classes9.dex */
public final class hgj extends Lambda implements Function0<String> {
    final /* synthetic */ lu2 $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hgj(lu2 lu2) {
        super(0);
        this.$key = lu2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getBitmap] mediaCacheKey not found, key=" + this.$key;
    }
}
