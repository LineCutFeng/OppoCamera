package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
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

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$launchLnsResultPage$1", f = "PhotoLnSViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class o1g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ tkb $launchParams;
    int label;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o1g(b bVar, tkb tkb, Continuation<? super o1g> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$launchParams = tkb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o1g(this.this$0, this.$launchParams, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            b bVar = this.this$0;
            Lazy<String> lazy = b.D;
            umb r = bVar.r();
            tkb tkb = this.$launchParams;
            r.getClass();
            Intrinsics.checkNotNullParameter(tkb, "launchParams");
            wmb wmb = r.f10882a;
            wmb.getClass();
            Intrinsics.checkNotNullParameter(tkb, "launchParams");
            vca vca = wmb.f11763a.get();
            if (vca != null) {
                vca.a(tkb);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.P("LiftAndShiftImpl", null, xmb.INSTANCE, 2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o1g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
