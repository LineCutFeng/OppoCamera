package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent;
import com.oplus.dmp.sdk.aiask.util.TraceEventProcessor;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: AIAskContainer.kt */
@DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$startAIAskInner$1", f = "AIAskContainer.kt", i = {}, l = {1136}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class i0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $follow;
    final /* synthetic */ String $query;
    final /* synthetic */ long $timestamp;
    int label;
    final /* synthetic */ AIAskContainer this$0;

    /* compiled from: AIAskContainer.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.AIAskContainer$startAIAskInner$1$1", f = "AIAskContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AIAskContainer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AIAskContainer aIAskContainer, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = aIAskContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AIAskContainer aIAskContainer = this.this$0;
                int i = AIAskContainer.B;
                aIAskContainer.A(false, false);
                y1c<String> y1c = u5m.b;
                if (y1c != null) {
                    y1c.a();
                }
                u5m.b = null;
                k5o k5o = u5m.c;
                if (k5o != null) {
                    k5o.a();
                }
                u5m.c = null;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AIAskContainer aIAskContainer, String str, long j, boolean z, Continuation<? super i0> continuation) {
        super(2, continuation);
        this.this$0 = aIAskContainer;
        this.$query = str;
        this.$timestamp = j;
        this.$follow = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i0(this.this$0, this.$query, this.$timestamp, this.$follow, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AIAskViewModel mViewModel = this.this$0.getMViewModel();
        String str = this.$query;
        long j = this.$timestamp;
        boolean z = this.$follow;
        mViewModel.getClass();
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        Logger.d("AIAskViewModel", "startAIAsk: [" + str.length() + "][queryId=" + j + "]", new Object[0]);
        ow owVar = mViewModel.c;
        owVar.h = str;
        owVar.i = String.valueOf(j);
        if (z) {
            i = mViewModel.k + 1;
        } else {
            i = 0;
        }
        mViewModel.k = i;
        TraceEventProcessor.Companion.getInstance().getDisplayResultEvent().setQueryId(String.valueOf(j));
        mViewModel.i = true;
        mViewModel.l = false;
        DmpAIAskAgent.DefaultImpls.startAIAsk$default(AIAskManager.Companion.getInstance(), String.valueOf(j), str, mViewModel.k, ArraysKt.asList(mViewModel.f16049a.a()), ArraysKt.asList(mViewModel.f16049a.d()), null, 32, null);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
