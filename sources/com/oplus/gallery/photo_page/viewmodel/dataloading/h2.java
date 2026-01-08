package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.bc8;
import com.oplus.aiunit.vision.cc8;
import com.oplus.aiunit.vision.dc8;
import com.oplus.aiunit.vision.ge1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uij;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.e2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: PhotoFrequencyCalculator.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoFrequencyCalculator$subscribeLoadDataFlow$1", f = "PhotoFrequencyCalculator.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class h2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ e2 this$0;

    /* compiled from: PhotoFrequencyCalculator.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Long> {
        final /* synthetic */ e2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e2 e2Var) {
            super(0);
            this.this$0 = e2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(this.this$0.d);
        }
    }

    /* compiled from: PhotoFrequencyCalculator.kt */
    /* loaded from: classes7.dex */
    public static final class b<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e2 f14584a;

        public b(e2 e2Var) {
            this.f14584a = e2Var;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            a.d dVar = (a.d) obj;
            kg8.x("FrequencyCalculator", 3, new i2(dVar));
            e2.a aVar = this.f14584a.b;
            if (aVar != null) {
                ((uij) aVar).a(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h2(e2 e2Var, Continuation<? super h2> continuation) {
        super(2, continuation);
        this.this$0 = e2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            e2 e2Var = this.this$0;
            MutableSharedFlow<a.d> mutableSharedFlow = e2Var.c;
            a aVar = new a(e2Var);
            ge1 ge1 = dc8.f3195a;
            Intrinsics.checkNotNullParameter(mutableSharedFlow, "<this>");
            Intrinsics.checkNotNullParameter(aVar, "emitIntervalMillisSelector");
            Flow flow = FlowKt.flow(new cc8(new bc8(aVar, mutableSharedFlow, null), null));
            b bVar = new b(this.this$0);
            this.label = 1;
            if (flow.collect(bVar, this) == coroutine_suspended) {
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
        return ((h2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
