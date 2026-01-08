package com.oplus.aiunit.vision;

import java.io.InputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperator.kt */
/* loaded from: classes9.dex */
public final class rrn extends Lambda implements Function0<String> {
    final /* synthetic */ InputStream $inputStream;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rrn(InputStream inputStream) {
        super(0);
        this.$inputStream = inputStream;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPhotoSize, inputStream from uri, inputStream: " + this.$inputStream;
    }
}
