package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class dah extends Lambda implements Function0<String> {
    public static final dah INSTANCE = new dah();

    public dah() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermarkMaster] isAiMasterWatermark = false";
    }
}
