package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class vp6 extends Lambda implements Function0<String> {
    final /* synthetic */ eme<f4j> $outputData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vp6(eme<f4j> eme) {
        super(0);
        this.$outputData = eme;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCompileResultChange resultCode:" + this.$outputData.f3756a;
    }
}
