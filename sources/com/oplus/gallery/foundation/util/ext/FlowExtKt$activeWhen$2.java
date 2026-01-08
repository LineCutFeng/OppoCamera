package com.oplus.gallery.foundation.util.ext;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: FlowExt.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u00022\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H@"}, d2 = {"T1", "T2", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "data", "t1", "t2", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.foundation.util.ext.FlowExtKt$activeWhen$2", f = "FlowExt.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\ncom/oplus/gallery/foundation/util/ext/FlowExtKt$activeWhen$2\n*L\n1#1,122:1\n*E\n"})
/* loaded from: classes9.dex */
public final class FlowExtKt$activeWhen$2 extends SuspendLambda implements Function5<FlowCollector<Object>, Object, Object, Object, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, Object, Boolean> $timingTransformer;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FlowExtKt$activeWhen$2(Function2<Object, Object, Boolean> function2, Continuation<? super FlowExtKt$activeWhen$2> continuation) {
        super(5, continuation);
        this.$timingTransformer = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            if (this.$timingTransformer.invoke(this.L$2, this.L$3).booleanValue()) {
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (flowCollector.emit(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        if (this.$timingTransformer.invoke(this.L$2, this.L$3).booleanValue()) {
            InlineMarker.mark(0);
            flowCollector.emit(obj2, this);
            InlineMarker.mark(1);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(FlowCollector<Object> flowCollector, Object obj, Object obj2, Object obj3, Continuation<? super Unit> continuation) {
        FlowExtKt$activeWhen$2 flowExtKt$activeWhen$2 = new FlowExtKt$activeWhen$2(this.$timingTransformer, continuation);
        flowExtKt$activeWhen$2.L$0 = flowCollector;
        flowExtKt$activeWhen$2.L$1 = obj;
        flowExtKt$activeWhen$2.L$2 = obj2;
        flowExtKt$activeWhen$2.L$3 = obj3;
        return flowExtKt$activeWhen$2.invokeSuspend(Unit.INSTANCE);
    }
}
