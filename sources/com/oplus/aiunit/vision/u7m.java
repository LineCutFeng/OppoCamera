package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class u7m extends Lambda implements Function0<String> {
    final /* synthetic */ byte[] $byteData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u7m(byte[] bArr) {
        super(0);
        this.$byteData = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[putTileToDiskCache] DEBUG_BYTE_ARRAY buffer:" + this.$byteData + " - " + this.$byteData.length;
    }
}
