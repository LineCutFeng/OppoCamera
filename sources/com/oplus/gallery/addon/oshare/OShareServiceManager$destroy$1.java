package com.oplus.gallery.addon.oshare;

import com.oplus.aiunit.vision.q8j;
import com.oplus.oshare.IOplusOshareCallback;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OShareServiceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.addon.oshare.OShareServiceManager$destroy$1", f = "OShareServiceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class OShareServiceManager$destroy$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OShareServiceManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OShareServiceManager$destroy$1(OShareServiceManager oShareServiceManager, Continuation<? super OShareServiceManager$destroy$1> continuation) {
        super(2, continuation);
        this.this$0 = oShareServiceManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OShareServiceManager$destroy$1 oShareServiceManager$destroy$1 = new OShareServiceManager$destroy$1(this.this$0, continuation);
        oShareServiceManager$destroy$1.L$0 = obj;
        return oShareServiceManager$destroy$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            q8j.e("OShareServiceManager", "[destroy]");
            OShareServiceManager oShareServiceManager = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                oShareServiceManager.oShareServiceUtil.unregisterCallback((IOplusOshareCallback) oShareServiceManager.oShareCallback);
                oShareServiceManager.oShareServiceUtil.stop();
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
            if (r2 != null) {
                q8j.f("OShareServiceManager", "[destroy] RemoteException = " + r2.getMessage(), null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OShareServiceManager$destroy$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
