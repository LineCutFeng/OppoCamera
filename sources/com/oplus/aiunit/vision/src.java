package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoThumbnailDecoder.kt */
/* loaded from: classes10.dex */
public final class src extends Lambda implements Function0<String> {
    final /* synthetic */ int $inputHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public src(int i) {
        super(0);
        this.$inputHeight = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[decodeFrameBitmapAtTime] error, because inputHeight is less than 0, inputHeight:" + this.$inputHeight;
    }
}
