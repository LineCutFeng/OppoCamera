package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class qsf extends Lambda implements Function0<String> {
    public static final qsf INSTANCE = new qsf();

    public qsf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkShowAiLightingRecommend] don't show guide, last close time is less one day";
    }
}
