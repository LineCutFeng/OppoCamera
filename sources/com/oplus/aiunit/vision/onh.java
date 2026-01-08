package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PresentationCast.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.presentation.PresentationCast$showPresentation$1", f = "PresentationCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class onh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ t5a $castDevice;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ lnh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public onh(lnh lnh, t5a t5a, Continuation<? super onh> continuation) {
        super(2, continuation);
        this.this$0 = lnh;
        this.$castDevice = t5a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        onh onh = new onh(this.this$0, this.$castDevice, continuation);
        onh.L$0 = obj;
        return onh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            kg8.e("PresentationCast", "showPresentation, " + this.this$0.m, null);
            lnh lnh = this.this$0;
            t73 t73 = lnh.m;
            if (t73 != null) {
                t5a t5a = this.$castDevice;
                try {
                    Result.Companion companion = Result.Companion;
                    t73.show();
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj2);
                if (r5 != null) {
                    jq.a("showPresentation, error: ", r5, "PresentationCast", null);
                    lnh.a(4, t5a, 3);
                }
                Result.m98boximpl(obj2);
            } else {
                lnh.a(4, this.$castDevice, 3);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((onh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
