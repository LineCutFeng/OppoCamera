package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthScanner.kt */
/* loaded from: classes9.dex */
public final class jw9 extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jw9(qlc qlc) {
        super(0);
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getHealthImageInfoByOcrItem], ScannedOcrResult ocrContent is empty!! so skip this item recognize, data:" + hma.l(this.$item.w());
    }
}
