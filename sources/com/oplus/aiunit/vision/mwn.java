package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class mwn extends Lambda implements Function0<String> {
    public static final mwn INSTANCE = new mwn();

    public mwn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermark] src_uri is not content(scheme) uri";
    }
}
