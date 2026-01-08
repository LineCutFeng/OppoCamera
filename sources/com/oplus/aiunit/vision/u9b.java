package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IpuBeautyProcessor.kt */
/* loaded from: classes10.dex */
public final class u9b extends Lambda implements Function0<String> {
    final /* synthetic */ AvEffect.n $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u9b(AvEffect.n nVar) {
        super(0);
        this.$it = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createSession,arguments info = " + this.$it.d;
    }
}
