package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class w7m extends Lambda implements Function1<byte[], Unit> {
    public static final w7m INSTANCE = new w7m();

    public w7m() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
        invoke(bArr);
        return Unit.INSTANCE;
    }

    public final void invoke(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        bi2.c(new ai2(bArr));
    }
}
