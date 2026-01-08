package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IDecoder.kt */
/* loaded from: classes9.dex */
public final class gsa extends Lambda implements Function0<String> {
    public static final gsa INSTANCE = new gsa();

    public gsa() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isSourceValid, decoderSource is null!";
    }
}
