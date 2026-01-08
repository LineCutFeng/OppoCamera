package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SlowMotionPipelineImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.SlowMotionPipelineImpl$sendMsg$1", f = "SlowMotionPipelineImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class oyk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ gyk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oyk(gyk gyk, Continuation<? super oyk> continuation) {
        super(2, continuation);
        this.this$0 = gyk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new oyk(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            gyk gyk = this.this$0;
            synchronized (gyk.e) {
                k8i<ryk> k8i = gyk.f4854a.v;
                if (k8i != null) {
                    ryk ryk = gyk.e;
                    int i = ryk.f9697a;
                    String str = ryk.b;
                    int i2 = ryk.c;
                    float f = ryk.d;
                    float f2 = ryk.e;
                    String str2 = ryk.f;
                    String str3 = ryk.g;
                    ryk.getClass();
                    k8i.a(new ryk(i, str, i2, f, f2, str2, str3));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((oyk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
