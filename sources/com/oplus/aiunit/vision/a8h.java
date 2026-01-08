package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerShareConvertHelper.kt */
/* loaded from: classes9.dex */
public final class a8h extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isNeedConvert;
    final /* synthetic */ List<fue> $paths;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a8h(List<fue> list, Boolean bool) {
        super(0);
        this.$paths = list;
        this.$isNeedConvert = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isNeedHdrConvert hdrVideoPaths:" + this.$paths + ", isAppSupportHdr:" + this.$isNeedConvert;
    }
}
