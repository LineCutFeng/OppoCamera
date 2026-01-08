package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelDBTableHelper.kt */
/* loaded from: classes8.dex */
public final class fzm extends Lambda implements Function0<String> {
    final /* synthetic */ fue $itemPath;
    final /* synthetic */ int $mediaId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fzm(int i, fue fue) {
        super(0);
        this.$mediaId = i;
        this.$itemPath = fue;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadTravelItems, mediaId:" + this.$mediaId + ", path:" + this.$itemPath;
    }
}
