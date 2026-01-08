package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.AIAskContainer;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: AIAskContainer.kt */
@DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$collectFlowData$4", f = "AIAskContainer.kt", i = {}, l = {CloudHttpStatusCode.BizFocusServerCode.HTTP_REQUEST_TOO_FREQUENT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AIAskContainer this$0;

    /* compiled from: AIAskContainer.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoroutineScope f7852a;
        public final /* synthetic */ AIAskContainer b;

        public a(CoroutineScope coroutineScope, AIAskContainer aIAskContainer) {
            this.f7852a = coroutineScope;
            this.b = aIAskContainer;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Integer num;
            String str = (String) obj;
            if (str != null) {
                num = Boxing.boxInt(str.length());
            } else {
                num = null;
            }
            int hashCode = this.f7852a.hashCode();
            Logger.d("AIAskContainer", ">>> onClick SuggestText: " + num + " [" + hashCode + "]", new Object[0]);
            if (str != null) {
                AIAskContainer aIAskContainer = this.b;
                aIAskContainer.getMViewModel().f16049a.b(str);
                AIAskContainer.v(aIAskContainer, str, true, true, 2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(AIAskContainer aIAskContainer, Continuation<? super o> continuation) {
        super(2, continuation);
        this.this$0 = aIAskContainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        o oVar = new o(this.this$0, continuation);
        oVar.L$0 = obj;
        return oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<String> mutableSharedFlow = this.this$0.getMViewModel().d;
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
        return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
