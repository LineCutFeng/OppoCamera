package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditVM.kt */
/* loaded from: classes10.dex */
public final class dyn extends Lambda implements Function0<String> {
    final /* synthetic */ rwn $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dyn(rwn rwn) {
        super(0);
        this.$item = rwn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[pictureAdd] item: " + this.$item;
    }
}
