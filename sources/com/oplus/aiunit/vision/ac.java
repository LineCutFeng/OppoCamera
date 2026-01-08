package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIFuncFeatureHelper.kt */
/* loaded from: classes9.dex */
public final class ac extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isFull;
    final /* synthetic */ String $series;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ac(boolean z, String str) {
        super(0);
        this.$isFull = z;
        this.$series = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isAIReflectionDeblurClarifySupport unsupported above os15.0, isFull:" + this.$isFull + ", firstApi:" + bi8.c0() + ", series:" + this.$series;
    }
}
