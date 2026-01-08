package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RemoveFavoritesOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.RemoveFavoritesOperation$onRun$1", f = "RemoveFavoritesOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class dqi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ eqi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dqi(eqi eqi, Continuation<? super dqi> continuation) {
        super(2, continuation);
        this.this$0 = eqi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new dqi(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ICloudSyncProxyDM c = e01.c();
            ArrayList<String> arrayList = this.this$0.i;
            ur7 ur7 = new ur7();
            Intrinsics.checkNotNullParameter(arrayList, "list");
            Intrinsics.checkNotNullParameter(ur7, "onBatch");
            Intrinsics.checkNotNullParameter(arrayList, "list");
            Intrinsics.checkNotNullParameter(ur7, "onBatch");
            c.Q0(new lz1(arrayList, 999, ur7).a());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((dqi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
