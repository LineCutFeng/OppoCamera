package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class dfe extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isCloseSound;
    final /* synthetic */ boolean $isTrimVideo;
    final /* synthetic */ boolean $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dfe(boolean z, boolean z2, boolean z3) {
        super(0);
        this.$it = z;
        this.$isCloseSound = z2;
        this.$isTrimVideo = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isNeedSaveNewOlive] return " + this.$it + ", isCloseSound=" + this.$isCloseSound + ", isTrimVideo=" + this.$isTrimVideo;
    }
}
