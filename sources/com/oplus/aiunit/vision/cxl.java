package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class cxl extends Lambda implements Function0<String> {
    public static final cxl INSTANCE = new cxl();

    public cxl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "doSingleOcrEmbedding, init ocr embedding engine fail, return";
    }
}
