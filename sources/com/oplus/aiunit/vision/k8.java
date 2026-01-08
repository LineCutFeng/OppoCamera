package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class k8 extends Lambda implements Function0<String> {
    public static final k8 INSTANCE = new k8();

    public k8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "recognizeFaces: Current picture contains no face.";
    }
}
