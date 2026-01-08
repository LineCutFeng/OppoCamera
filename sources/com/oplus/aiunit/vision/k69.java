package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifThumbnailLoader.kt */
/* loaded from: classes10.dex */
public final class k69 extends Lambda implements Function0<String> {
    final /* synthetic */ sxi $resourceKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k69(sxi sxi) {
        super(0);
        this.$resourceKey = sxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateLoadJob] failed to request bitmap, resourceKey=" + this.$resourceKey;
    }
}
