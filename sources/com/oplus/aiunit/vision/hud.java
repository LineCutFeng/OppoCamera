package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class hud extends Lambda implements Function0<String> {
    public static final hud INSTANCE = new hud();

    public hud() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scanData, init ocr embedding engine fail, return";
    }
}
