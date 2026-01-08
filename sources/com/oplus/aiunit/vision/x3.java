package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class x3 extends Lambda implements Function0<String> {
    public static final x3 INSTANCE = new x3();

    public x3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "scanImage, imageFeatureToCvFaceClustersList failed, result is empty";
    }
}
