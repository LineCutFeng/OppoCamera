package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: NormalEliminateEntranceHelper.kt */
/* loaded from: classes10.dex */
public final class kld extends Lambda implements Function0<Unit> {
    final /* synthetic */ Size $size;
    final /* synthetic */ jld this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kld(jld jld, Size size) {
        super(0);
        this.this$0 = jld;
        this.$size = size;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.a(this.$size);
    }
}
