package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerShareConvertHelper.kt */
/* loaded from: classes9.dex */
public final class z7h extends Lambda implements Function0<String> {
    final /* synthetic */ List<fue> $heifPicPaths;
    final /* synthetic */ Boolean $isNeedConvertImage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z7h(List<fue> list, Boolean bool) {
        super(0);
        this.$heifPicPaths = list;
        this.$isNeedConvertImage = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isNeedHEIFConvert HEIFPicPaths:" + this.$heifPicPaths + ", isNeedConvertImage:" + this.$isNeedConvertImage + ", needConvert:" + this.$isNeedConvertImage;
    }
}
