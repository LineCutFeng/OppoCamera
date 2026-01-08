package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class uhi extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $canRecovery;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uhi(boolean z) {
        super(0);
        this.$canRecovery = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getCompatibleOliveVideoRecord] get from mute file, result=");
        sb.append(!this.$canRecovery);
        return sb.toString();
    }
}
