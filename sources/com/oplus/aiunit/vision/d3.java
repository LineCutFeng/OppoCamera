package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class d3 extends Lambda implements Function0<String> {
    public static final d3 INSTANCE = new d3();

    public d3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getFaceInfoList: scanImage failed.";
    }
}
