package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareConvertHelper.kt */
/* loaded from: classes8.dex */
public final class w6k extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isNeedConvert;
    final /* synthetic */ List<fue> $paths;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w6k(List<fue> list, Boolean bool) {
        super(0);
        this.$paths = list;
        this.$isNeedConvert = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isNeedHdrConvert hdrVideoPaths:" + this.$paths + ", isAppSupportHdr:" + this.$isNeedConvert;
    }
}
