package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerShareConvertHelper.kt */
/* loaded from: classes9.dex */
public final class y7h extends Lambda implements Function0<String> {
    final /* synthetic */ List<fue> $hdrVideoPaths;
    final /* synthetic */ Boolean $isNeedConvertVideo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y7h(List<fue> list, Boolean bool) {
        super(0);
        this.$hdrVideoPaths = list;
        this.$isNeedConvertVideo = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isNeedHdrConvert hdrVideoPaths:" + this.$hdrVideoPaths + ", isAppSupportHdr:" + this.$isNeedConvertVideo;
    }
}
