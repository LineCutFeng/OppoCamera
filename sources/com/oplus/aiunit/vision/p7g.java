package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class p7g extends Lambda implements Function0<String> {
    final /* synthetic */ sxi $resourceKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p7g(sxi sxi) {
        super(0);
        this.$resourceKey = sxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getLargeThumbnailDrawable] fail to request bitmap, resourceKey=" + this.$resourceKey + " return null";
    }
}
