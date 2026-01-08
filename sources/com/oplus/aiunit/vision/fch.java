package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r1m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackContract.kt */
/* loaded from: classes9.dex */
public final class fch extends Lambda implements Function0<String> {
    final /* synthetic */ r1m.d $currentThumbLineContractState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fch(r1m.d dVar) {
        super(0);
        this.$currentThumbLineContractState = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePlaybackProgress] viewHolder not found, position=" + this.$currentThumbLineContractState.f9245a;
    }
}
