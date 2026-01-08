package com.oplus.aiunit.vision;

import android.location.Address;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GeoConfig.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.model.config.allowlist.GeoConfig$convertToLegallyBlock$3$1", f = "GeoConfig.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class kw8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super eq4>, Object> {
    final /* synthetic */ Address $address;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kw8(Address address, Continuation<? super kw8> continuation) {
        super(2, continuation);
        this.$address = address;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kw8(this.$address, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            iw8 iw8 = iw8.j;
            Address address = this.$address;
            this.label = 1;
            iw8.getClass();
            obj = BuildersKt.withContext(Dispatchers.getIO(), new jw8(address, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super eq4> continuation) {
        return ((kw8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
