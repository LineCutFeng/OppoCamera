package com.oplus.aiunit.vision;

import java.io.FileInputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperator.kt */
/* loaded from: classes9.dex */
public final class srn extends Lambda implements Function0<String> {
    final /* synthetic */ FileInputStream $inputStream;
    final /* synthetic */ orn $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public srn(FileInputStream fileInputStream, orn orn) {
        super(0);
        this.$inputStream = fileInputStream;
        this.$this_runCatching = orn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPhotoSize, inputStream from filePath, inputStream: " + this.$inputStream + ", filePath: " + que.b.a(this.$this_runCatching.e) + ' ';
    }
}
