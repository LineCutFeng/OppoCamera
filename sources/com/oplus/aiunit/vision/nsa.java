package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class nsa extends Lambda implements Function0<String> {
    public static final nsa INSTANCE = new nsa();

    public nsa() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[compressBitmap] the image exportDestination uri is null";
    }
}
