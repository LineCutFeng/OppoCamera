package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Transform3DLutGenerator.kt */
/* loaded from: classes8.dex */
public final class wom extends Lambda implements Function0<String> {
    final /* synthetic */ byte[] $fileBytes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wom(byte[] bArr) {
        super(0);
        this.$fileBytes = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<generateTrans3dLUT>: invalid file size, not multiple of 4: " + this.$fileBytes.length;
    }
}
