package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class axl extends Lambda implements Function0<String> {
    public static final axl INSTANCE = new axl();

    public axl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "doSingleOcrEmbedding, ocr text is not allowed embedding, return";
    }
}
