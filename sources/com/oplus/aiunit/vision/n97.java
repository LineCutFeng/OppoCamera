package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnhanceTextImageCodec.kt */
/* loaded from: classes9.dex */
public final class n97 extends mw1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n97(String str, byte[] bArr) {
        super(str, bArr);
        Intrinsics.checkNotNullParameter(bArr, "magicNumber");
    }

    @Override // com.oplus.aiunit.vision.ona
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.mw1
    public final byte[] l() {
        return cjl.h;
    }

    @Override // com.oplus.aiunit.vision.mw1
    public final String m() {
        return "EnhanceTextImageCodec";
    }
}
