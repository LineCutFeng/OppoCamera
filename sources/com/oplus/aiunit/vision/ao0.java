package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlgoBootstrap.kt */
/* loaded from: classes9.dex */
public final class ao0 extends Lambda implements Function0<String> {
    final /* synthetic */ pg1 $algoInfo;
    final /* synthetic */ AvEffect $effect;
    final /* synthetic */ boolean $effectChangeColor;
    final /* synthetic */ InputSourceType $inputType;
    final /* synthetic */ String $metaProviderPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ao0(AvEffect avEffect, pg1 pg1, String str, InputSourceType inputSourceType, boolean z) {
        super(0);
        this.$effect = avEffect;
        this.$algoInfo = pg1;
        this.$metaProviderPath = str;
        this.$inputType = inputSourceType;
        this.$effectChangeColor = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[registerEffects] algoInfo,  effect name = " + this.$effect.b() + ", supportHDR = " + this.$algoInfo.e() + ", hdrSchemes = " + this.$algoInfo.b() + ",  hdrEditSchemes = " + this.$algoInfo.f() + " metaProviderPath = " + this.$metaProviderPath + " inputSourceType = " + this.$inputType.getTypeName() + ", effectChangeColor = " + this.$effectChangeColor;
    }
}
