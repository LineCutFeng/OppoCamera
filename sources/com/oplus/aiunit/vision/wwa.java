package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class wwa extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $imageEdited;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wwa(boolean z) {
        super(0);
        this.$imageEdited = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "imageEdited = " + this.$imageEdited;
    }
}
