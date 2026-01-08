package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: AIAskContainer.kt */
@DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$collectFlowData$3", f = "AIAskContainer.kt", i = {}, l = {Const.TRANSFORM_CODE_INPUT_MAP_INDEX_INVALID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AIAskContainer this$0;

    /* compiled from: AIAskContainer.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoroutineScope f7395a;
        public final /* synthetic */ AIAskContainer b;

        public a(CoroutineScope coroutineScope, AIAskContainer aIAskContainer) {
            this.f7395a = coroutineScope;
            this.b = aIAskContainer;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            nw nwVar = (nw) obj;
            boolean z = nwVar.b;
            int hashCode = this.f7395a.hashCode();
            Logger.d("AIAskContainer", ">>> container onClickResult: isMore=" + z + " [" + hashCode + "]", new Object[0]);
            boolean z2 = nwVar.b;
            AIAskContainer aIAskContainer = this.b;
            if (z2) {
                AIAskViewModel mViewModel = aIAskContainer.getMViewModel();
                Job unused = BuildersKt__Builders_commonKt.launch$default(mViewModel.h, null, null, new q0(mViewModel, false, null), 3, null);
                return BuildersKt.withContext(Dispatchers.getMain(), new m(aIAskContainer, null), continuation);
            }
            aIAskContainer.getMViewModel().f16049a.c(nwVar.f7796a);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n(AIAskContainer aIAskContainer, Continuation<? super n> continuation) {
        super(2, continuation);
        this.this$0 = aIAskContainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        n nVar = new n(this.this$0, continuation);
        nVar.L$0 = obj;
        return nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<nw> mutableSharedFlow = this.this$0.getMViewModel().e;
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
        return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
