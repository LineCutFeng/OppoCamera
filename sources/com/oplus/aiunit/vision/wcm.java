package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelinePreLoader.kt */
/* loaded from: classes8.dex */
public final class wcm extends Lambda implements Function0<String> {
    final /* synthetic */ int $mediaId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wcm(int i) {
        super(0);
        this.$mediaId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "preloadLastBitmap, " + this.$mediaId;
    }
}
