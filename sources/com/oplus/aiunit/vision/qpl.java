package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TBLPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class qpl extends Lambda implements Function0<String> {
    final /* synthetic */ Effect $effect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qpl(Effect effect) {
        super(0);
        this.$effect = effect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<setVideoPlayEffects> set video effect : " + this.$effect;
    }
}
