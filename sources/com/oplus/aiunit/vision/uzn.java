package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkStyleUserConfigLoaderImpl.kt */
/* loaded from: classes9.dex */
public final class uzn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isFromCameraEditType;
    final /* synthetic */ List<String> $styleIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uzn(List<String> list, boolean z) {
        super(0);
        this.$styleIds = list;
        this.$isFromCameraEditType = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[clearUserConfigFromFileAndCache] start, styleId" + this.$styleIds + ", isFromCameraEditType" + this.$isFromCameraEditType;
    }
}
