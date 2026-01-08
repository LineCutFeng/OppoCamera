package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.assets.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class rx3 extends Lambda implements Function1<Deferred<? extends b>, Unit> {
    final /* synthetic */ b71 $asset;
    final /* synthetic */ fx3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rx3(fx3 fx3, b71 b71) {
        super(1);
        this.this$0 = fx3;
        this.$asset = b71;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Deferred<? extends b> deferred) {
        invoke(deferred);
        return Unit.INSTANCE;
    }

    public final void invoke(Deferred<? extends b> deferred) {
        Intrinsics.checkNotNullParameter(deferred, "job");
        this.this$0.q.put(this.$asset, deferred);
    }
}
