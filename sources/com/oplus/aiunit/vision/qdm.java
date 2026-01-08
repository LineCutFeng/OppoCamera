package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.rcm;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelineTabConfig.kt */
@DebugMetadata(c = "com.oplus.gallery.timelinepage.TimelineTabConfig$generateDaySWConfig$1$2", f = "TimelineTabConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class qdm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ x8j $SWConfig;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qdm(x8j x8j, Continuation<? super qdm> continuation) {
        super(2, continuation);
        this.$SWConfig = x8j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qdm(this.$SWConfig, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = rcm.f9373a;
            x8j x8j = this.$SWConfig;
            Intrinsics.checkNotNullParameter(x8j, "swConfig");
            rcm.g = x8j;
            rcm.c cVar = rcm.f;
            if (cVar == null || !rcm.d(x8j, cVar)) {
                rcm.c cVar2 = new rcm.c(x8j.i, x8j.r, x8j.f, x8j.g);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                r8j.l(context, null, "time_pre_load_config_cache_key", ydb.h(cVar2));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qdm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
