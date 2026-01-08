package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IDecoder.kt */
/* loaded from: classes9.dex */
public final class hsa extends Lambda implements Function0<String> {
    public static final hsa INSTANCE = new hsa();

    public hsa() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isSourceValid, decoderSource is invalid!";
    }
}
