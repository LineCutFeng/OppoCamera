package com.oplus.aiunit.vision;

import java.io.FileInputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperator.kt */
/* loaded from: classes9.dex */
public final class trn extends Lambda implements Function0<String> {
    final /* synthetic */ FileInputStream $inputStream;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public trn(FileInputStream fileInputStream) {
        super(0);
        this.$inputStream = fileInputStream;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPhotoSize, inputStream from fileDescriptor, inputStream: " + this.$inputStream;
    }
}
