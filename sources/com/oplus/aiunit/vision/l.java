package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.data.QueryScope;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.AIAskContainer;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: AIAskContainer.kt */
@DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$collectFlowData$2", f = "AIAskContainer.kt", i = {}, l = {397}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AIAskContainer this$0;

    /* compiled from: AIAskContainer.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoroutineScope f6562a;
        public final /* synthetic */ AIAskContainer b;

        public a(CoroutineScope coroutineScope, AIAskContainer aIAskContainer) {
            this.f6562a = coroutineScope;
            this.b = aIAskContainer;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Reference reference = (Reference) obj;
            int docID = reference.getDocID();
            QueryScope dataType = reference.getDataType();
            int hashCode = this.f6562a.hashCode();
            StringBuilder sb = new StringBuilder(">>> onClick onShareResult: docId=");
            sb.append(docID);
            sb.append(" dataType=");
            sb.append(dataType);
            sb.append(" [");
            Logger.d("AIAskContainer", cic.a(sb, hashCode, "]"), new Object[0]);
            this.b.getMViewModel().f16049a.c(reference);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(AIAskContainer aIAskContainer, Continuation<? super l> continuation) {
        super(2, continuation);
        this.this$0 = aIAskContainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        l lVar = new l(this.this$0, continuation);
        lVar.L$0 = obj;
        return lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<Reference> mutableSharedFlow = this.this$0.getMViewModel().g;
            a aVar = new a((CoroutineScope) this.L$0, this.this$0);
            this.label = 1;
            if (mutableSharedFlow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
