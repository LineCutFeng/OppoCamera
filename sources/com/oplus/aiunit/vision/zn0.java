package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlgoBootstrap.kt */
/* loaded from: classes9.dex */
public final class zn0 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<AvEffect, String> $mapping;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zn0(Map<AvEffect, String> map) {
        super(0);
        this.$mapping = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "registerEffects: mapping : " + CollectionsKt___CollectionsKt.joinToString$default(this.$mapping.values(), ", ", null, null, 0, null, null, 62, null);
    }
}
