package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class ne4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $layoutSlot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ne4(int i) {
        super(0);
        this.$layoutSlot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("extractLivePhoto: find no artifact for targetSlot = "), this.$layoutSlot, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
