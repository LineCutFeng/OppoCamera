package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class q7g extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q7g(qlc qlc) {
        super(0);
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getLargeThumbnailDrawable] fail to create resourceKey, path=" + this.$mediaItem.b + " return null";
    }
}
