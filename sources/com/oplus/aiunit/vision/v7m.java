package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class v7m extends Lambda implements Function1<Integer, byte[]> {
    public static final v7m INSTANCE = new v7m();

    public v7m() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ byte[] invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final byte[] invoke(int i) {
        return bi2.a(i).c;
    }
}
