package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvEffectInfo.kt */
/* loaded from: classes9.dex */
public final class ch1 extends Lambda implements Function0<String> {
    final /* synthetic */ aia<?> $parameter;
    final /* synthetic */ AvEffect.ArgumentType $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ch1(aia<?> aia, AvEffect.ArgumentType argumentType) {
        super(0);
        this.$parameter = aia;
        this.$type = argumentType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[metaConvertArgumentList] parameter name = " + this.$parameter.getIdentifier() + " handle = " + this.$parameter.getIdentifier() + ", type = " + this.$type + ", extras = " + this.$parameter.getExtras();
    }
}
