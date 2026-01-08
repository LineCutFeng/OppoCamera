package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrOliveTransformImpl.kt */
/* loaded from: classes6.dex */
public final class ts9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $tmpFilePath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ts9(String str) {
        super(0);
        this.$tmpFilePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "convertOliveToImageAndVideo filePath:" + hma.l(this.$tmpFilePath);
    }
}
