package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class iud extends Lambda implements Function0<String> {
    public static final iud INSTANCE = new iud();

    public iud() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scanData, needScanMediaList,needOnlyUpdateDbMediaList and needRescanList is empty";
    }
}
