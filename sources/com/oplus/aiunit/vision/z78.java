package com.oplus.aiunit.vision;

import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class z78 extends Lambda implements Function0<String> {
    final /* synthetic */ UltraHdrInfo $ultraHdrInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z78(UltraHdrInfo ultraHdrInfo) {
        super(0);
        this.$ultraHdrInfo = ultraHdrInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[localHdrToUltraHdr] ultraHdrInfo:" + this.$ultraHdrInfo.toDetailString();
    }
}
