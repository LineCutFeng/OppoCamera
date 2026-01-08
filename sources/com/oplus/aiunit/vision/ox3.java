package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class ox3 extends Lambda implements Function3<Deferred<? extends b71>, b71, Boolean, Unit> {
    final /* synthetic */ String $key;
    final /* synthetic */ Function3<String, b71, Boolean, Unit> $reply;
    final /* synthetic */ fx3 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function3<? super java.lang.String, ? super com.oplus.aiunit.vision.b71, ? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ox3(fx3 fx3, String str, Function3<? super String, ? super b71, ? super Boolean, Unit> function3) {
        super(3);
        this.this$0 = fx3;
        this.$key = str;
        this.$reply = function3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Deferred<? extends b71> deferred, b71 b71, Boolean bool) {
        invoke(deferred, b71, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Deferred<? extends b71> deferred, b71 b71, boolean z) {
        Intrinsics.checkNotNullParameter(deferred, "job");
        this.this$0.p.remove(this.$key);
        this.$reply.invoke(this.$key, b71, Boolean.valueOf(z));
    }
}
