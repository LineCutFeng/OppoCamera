package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEditVM.kt */
/* loaded from: classes10.dex */
public final class idn extends Lambda implements Function0<String> {
    final /* synthetic */ String $entrance;
    final /* synthetic */ boolean $isRestoreWatermark;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public idn(boolean z, String str) {
        super(0);
        this.$isRestoreWatermark = z;
        this.$entrance = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "reapplyEffects, isRestoreWatermark=" + this.$isRestoreWatermark + ", entrance=" + this.$entrance;
    }
}
