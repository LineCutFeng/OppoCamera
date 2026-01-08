package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextOcrFuncFactory.kt */
/* loaded from: classes8.dex */
public final class lxl extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;
    final /* synthetic */ int $shotSceneType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lxl(int i, boolean z) {
        super(0);
        this.$shotSceneType = i;
        this.$it = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldSuppressScanWhenCameraView] sceneType: " + this.$shotSceneType + ", noNeedScan:" + this.$it;
    }
}
