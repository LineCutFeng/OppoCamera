package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryProviderSource.kt */
/* loaded from: classes9.dex */
public final class mm8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Integer> $mediaIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mm8(List<Integer> list) {
        super(0);
        this.$mediaIds = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[convertSearchResultsToCloudCursor] mediaIds:" + this.$mediaIds;
    }
}
