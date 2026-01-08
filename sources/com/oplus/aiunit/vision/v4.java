package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class v4 extends Lambda implements Function0<String> {
    final /* synthetic */ AIBestTakeState $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v4(AIBestTakeState aIBestTakeState) {
        super(0);
        this.$state = aIBestTakeState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onBestTakeStateChanged state: " + this.$state;
    }
}
