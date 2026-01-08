package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class nx3 extends Lambda implements Function1<Deferred<? extends b71>, Unit> {
    final /* synthetic */ String $key;
    final /* synthetic */ fx3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nx3(fx3 fx3, String str) {
        super(1);
        this.this$0 = fx3;
        this.$key = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Deferred<? extends b71> deferred) {
        invoke(deferred);
        return Unit.INSTANCE;
    }

    public final void invoke(Deferred<? extends b71> deferred) {
        Intrinsics.checkNotNullParameter(deferred, "job");
        this.this$0.p.put(this.$key, deferred);
    }
}
