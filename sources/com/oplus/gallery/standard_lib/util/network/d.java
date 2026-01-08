package com.oplus.gallery.standard_lib.util.network;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: NetworkMonitor.kt */
@DebugMetadata(c = "com.oplus.gallery.standard_lib.util.network.NetworkMonitor$observeNetWorkStatusJob$1", f = "NetworkMonitor.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    /* compiled from: NetworkMonitor.kt */
    /* loaded from: classes10.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public static final a<T> f15577a = new a<>();

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            NetworkMonitor.c cVar = (NetworkMonitor.c) obj;
            Integer num = cVar.f15576a;
            if (num != null && num.intValue() == 2) {
                kg8.c("NetworkMonitor", 3, new b(cVar));
            } else {
                kg8.c("NetworkMonitor", 3, c.INSTANCE);
            }
            ArrayList<NetworkMonitor.b> arrayList = NetworkMonitor.f15575a;
            NetworkMonitor.g(cVar.b);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(null), 2, null);
            return Unit.INSTANCE;
        }
    }

    public d(Continuation<? super d> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow debounce = FlowKt.debounce(NetworkMonitor.f, 100);
            FlowCollector flowCollector = a.f15577a;
            this.label = 1;
            if (debounce.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
