package com.oplus.aiunit.vision;

import android.util.Pair;
import com.oplus.tblplayer.processor.ScaleTransformation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class edj extends Lambda implements Function0<String> {
    final /* synthetic */ ScaleTransformation $effect;
    final /* synthetic */ Pair<Float, Float> $scale;
    final /* synthetic */ gdj this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public edj(ScaleTransformation scaleTransformation, Pair<Float, Float> pair, gdj gdj) {
        super(0);
        this.$effect = scaleTransformation;
        this.$scale = pair;
        this.this$0 = gdj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] create effect : " + this.$effect + " , scale : " + this.$scale + " , eisInfo : " + this.this$0.f4540a;
    }
}
