package com.oplus.support.dmp.aiask.viewmodel;

import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.oplus.aiunit.vision.bfi;
import com.oplus.aiunit.vision.k5o;
import com.oplus.aiunit.vision.l0;
import com.oplus.aiunit.vision.nw;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.ow;
import com.oplus.aiunit.vision.u5m;
import com.oplus.aiunit.vision.y1c;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.aiask.ExceptionState;
import com.oplus.dmp.sdk.aiask.NotSupportState;
import com.oplus.dmp.sdk.aiask.PrepareState;
import com.oplus.dmp.sdk.aiask.ReadyState;
import com.oplus.dmp.sdk.aiask.RuntimeState;
import com.oplus.dmp.sdk.aiask.data.QueryScope;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskAgent;
import com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback;
import com.oplus.dmp.sdk.aiask.util.TraceEventProcessor;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AIAskViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/support/dmp/aiask/viewmodel/AIAskViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/oplus/dmp/sdk/aiask/interfaces/DmpAIAskCallback;", "<init>", "()V", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AIAskViewModel extends ViewModel implements DmpAIAskCallback {

    /* renamed from: a  reason: collision with root package name */
    public l0 f16049a = new a();
    public final MutableSharedFlow<ow> b = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    public final ow c = new ow(null, false, null, null, false, null, null, 8191);
    public final MutableSharedFlow<String> d = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 6, null);
    public final MutableSharedFlow<nw> e = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 6, null);
    public final MutableStateFlow<Boolean> f = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final MutableSharedFlow<Reference> g = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final CoroutineScope h = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    public boolean i = true;
    public boolean j = true;
    public int k;
    public volatile boolean l;

    /* compiled from: AIAskViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a implements l0 {
        @Override // com.oplus.aiunit.vision.l0
        public final QueryScope[] a() {
            return l0.a.a();
        }

        @Override // com.oplus.aiunit.vision.l0
        public final void b(String str) {
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        }

        @Override // com.oplus.aiunit.vision.l0
        public final void c(Reference reference) {
            Intrinsics.checkNotNullParameter(reference, "reference");
        }

        @Override // com.oplus.aiunit.vision.l0
        public final QueryScope[] d() {
            return new QueryScope[0];
        }

        @Override // com.oplus.aiunit.vision.l0
        public final void onAIAskStateChanged(AIAskState<?, ?> aIAskState) {
            Intrinsics.checkNotNullParameter(aIAskState, "state");
        }
    }

    /* compiled from: AIAskViewModel.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel$onClickResult$1", f = "AIAskViewModel.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ nw $clickResultData;
        int label;
        final /* synthetic */ AIAskViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AIAskViewModel aIAskViewModel, nw nwVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = aIAskViewModel;
            this.$clickResultData = nwVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$clickResultData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<nw> mutableSharedFlow = this.this$0.e;
                nw nwVar = this.$clickResultData;
                this.label = 1;
                if (mutableSharedFlow.emit(nwVar, this) == coroutine_suspended) {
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
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIAskViewModel.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel$onResultResponse$2", f = "AIAskViewModel.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AIAskViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AIAskViewModel aIAskViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = aIAskViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIAskViewModel aIAskViewModel = this.this$0;
                MutableSharedFlow<ow> mutableSharedFlow = aIAskViewModel.b;
                ow owVar = aIAskViewModel.c;
                this.label = 1;
                if (mutableSharedFlow.emit(owVar, this) == coroutine_suspended) {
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
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIAskViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ AIAskViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AIAskViewModel aIAskViewModel) {
            super(0);
            this.this$0 = aIAskViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AIAskViewModel.y(this.this$0, RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_2);
        }
    }

    /* compiled from: AIAskViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ AIAskViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AIAskViewModel aIAskViewModel) {
            super(0);
            this.this$0 = aIAskViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AIAskViewModel.y(this.this$0, RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_3);
        }
    }

    /* compiled from: AIAskViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ AIAskViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AIAskViewModel aIAskViewModel) {
            super(0);
            this.this$0 = aIAskViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AIAskViewModel.y(this.this$0, RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_4);
        }
    }

    /* compiled from: AIAskViewModel.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel$refreshAIAskState$4", f = "AIAskViewModel.kt", i = {}, l = {398}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AIAskState<?, ?> $state;
        int label;
        final /* synthetic */ AIAskViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(AIAskViewModel aIAskViewModel, AIAskState<?, ?> aIAskState, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = aIAskViewModel;
            this.$state = aIAskState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ow owVar = this.this$0.c;
                AIAskState<?, ?> aIAskState = this.$state;
                AIAskState<?, ?> aIAskState2 = owVar.f8247a;
                owVar.b = aIAskState2;
                owVar.f8247a = aIAskState;
                if (aIAskState2 != null) {
                    num = Boxing.boxInt(aIAskState2.stateCode());
                } else {
                    num = null;
                }
                int stateCode = aIAskState.stateCode();
                Logger.d("AIAskViewModel", "refreshAIAskState, [" + num + "] to [" + stateCode + "]", new Object[0]);
                AIAskViewModel aIAskViewModel = this.this$0;
                MutableSharedFlow<ow> mutableSharedFlow = aIAskViewModel.b;
                ow owVar2 = aIAskViewModel.c;
                this.label = 1;
                if (mutableSharedFlow.emit(owVar2, this) == coroutine_suspended) {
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
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIAskViewModel.kt */
    @DebugMetadata(c = "com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel$refreshAIAskState$5", f = "AIAskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AIAskState<?, ?> $state;
        int label;
        final /* synthetic */ AIAskViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(AIAskViewModel aIAskViewModel, AIAskState<?, ?> aIAskState, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = aIAskViewModel;
            this.$state = aIAskState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.f16049a.onAIAskStateChanged(this.$state);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void y(AIAskViewModel aIAskViewModel, RuntimeState.RuntimeStateEnum runtimeStateEnum) {
        synchronized (aIAskViewModel) {
            if (!aIAskViewModel.l) {
                aIAskViewModel.C(new RuntimeState(runtimeStateEnum));
            }
        }
    }

    public final void A(String str) {
        ow owVar = this.c;
        if (!Intrinsics.areEqual(owVar.g, str)) {
            owVar.g = str;
            StringsKt__StringBuilderJVMKt.clear(owVar.j);
            owVar.l.clear();
            owVar.m.clear();
        }
    }

    public final void B(nw nwVar) {
        Intrinsics.checkNotNullParameter(nwVar, "clickResultData");
        StringBuilder sb = new StringBuilder(">>> onClickResult: isMore=");
        boolean z = nwVar.b;
        sb.append(z);
        int i = 0;
        Logger.d("AIAskViewModel", sb.toString(), new Object[0]);
        if (!z) {
            AIAskManager instance = AIAskManager.Companion.getInstance();
            Reference reference = nwVar.f7796a;
            DmpAIAskAgent.DefaultImpls.jumpToDestination$default(instance, reference, false, 2, null);
            int docID = reference.getDocID();
            QueryScope dataType = reference.getDataType();
            Logger.d("AIAskViewModel", ">>> onClickResult: docId=" + docID + " dataType=" + dataType, new Object[0]);
            String obj = reference.getDataType().toString();
            TraceEventProcessor.Companion companion = TraceEventProcessor.Companion;
            Map<String, Integer> referenceOperate = companion.getInstance().getResultResponseEvent().getReferenceOperate();
            Integer num = companion.getInstance().getResultResponseEvent().getReferenceOperate().get(obj);
            if (num != null) {
                i = num.intValue();
            }
            referenceOperate.put(obj, Integer.valueOf(i + 1));
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.h, null, null, new b(this, nwVar, null), 3, null);
    }

    public final synchronized void C(AIAskState<?, ?> aIAskState) {
        boolean z;
        Intrinsics.checkNotNullParameter(aIAskState, "state");
        boolean z2 = false;
        Logger.d("AIAskViewModel", "refreshAIAskState, state: [" + aIAskState.stateCode() + "], inRequestStage: " + this.c.c, new Object[0]);
        if (aIAskState instanceof RuntimeState) {
            RuntimeState.RuntimeStateEnum runtimeStateEnum = RuntimeState.RuntimeStateEnum.STATE_RETRIEVE;
            RuntimeState.RuntimeStateEnum runtimeStateEnum2 = RuntimeState.RuntimeStateEnum.STATE_LLM_ANSWER;
            RuntimeState.RuntimeStateEnum state = ((RuntimeState) aIAskState).getState();
            if (state.compareTo(runtimeStateEnum) < 0 || state.compareTo(runtimeStateEnum2) > 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (((RuntimeState) aIAskState).getState() == runtimeStateEnum && this.i) {
                    StringsKt__StringBuilderJVMKt.clear(this.c.j);
                    C(new RuntimeState(RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_2));
                }
                return;
            }
        }
        RuntimeState.RuntimeStateEnum runtimeStateEnum3 = RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_1;
        int code = runtimeStateEnum3.getCode();
        RuntimeState.RuntimeStateEnum runtimeStateEnum4 = RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_3;
        int code2 = runtimeStateEnum4.getCode();
        int stateCode = aIAskState.stateCode();
        if (code <= stateCode && stateCode <= code2) {
            z2 = true;
        }
        if (z2) {
            Object state2 = aIAskState.getState();
            if (state2 == runtimeStateEnum3) {
                bfi.b(this.h, 1000, true, new d(this));
            } else if (state2 == RuntimeState.RuntimeStateEnum.STATE_FAKE_STAGE_2) {
                bfi.b(this.h, 1000, true, new e(this));
            } else if (state2 == runtimeStateEnum4) {
                bfi.b(this.h, 1000, true, new f(this));
            } else {
                bfi.a(true);
            }
        } else {
            bfi.a(true);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.h, null, null, new g(this, aIAskState, null), 3, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this.h, Dispatchers.getMain(), null, new h(this, aIAskState, null), 2, null);
    }

    public final void D() {
        Integer num;
        ow owVar = this.c;
        String str = owVar.h;
        if (str != null) {
            num = Integer.valueOf(str.length());
        } else {
            num = null;
        }
        Logger.d("AIAskViewModel", "stopAIAsk: [" + num + "][queryId=" + owVar.g + "]", new Object[0]);
        this.i = false;
        JobKt__JobKt.cancelChildren$default(this.h.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        StringsKt__StringBuilderJVMKt.clear(owVar.j);
        owVar.i = null;
        if (owVar.h != null) {
            owVar.h = null;
            AIAskManager.Companion.getInstance().stopAIAsk(String.valueOf(owVar.g));
        }
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public final void onAIAskStateChanged(AIAskState<?, ?> aIAskState) {
        Object obj;
        Intrinsics.checkNotNullParameter(aIAskState, "state");
        boolean z = false;
        Logger.d("AIAskViewModel", onb.a("onAIAskStateChanged, state: [", aIAskState.stateCode(), "]"), new Object[0]);
        Object state = aIAskState.getState();
        RuntimeState.RuntimeStateEnum runtimeStateEnum = RuntimeState.RuntimeStateEnum.STATE_LOADING;
        if (state == runtimeStateEnum || aIAskState.getState() == RuntimeState.RuntimeStateEnum.STATE_FINISH) {
            z = true;
        }
        this.l = z;
        AIAskState<?, ?> aIAskState2 = this.c.f8247a;
        if (!(aIAskState instanceof ReadyState) || (aIAskState2 instanceof NotSupportState) || (aIAskState2 instanceof PrepareState) || aIAskState2 == null) {
            Object obj2 = null;
            if (aIAskState instanceof ExceptionState) {
                if (aIAskState2 != null) {
                    obj = aIAskState2.getState();
                } else {
                    obj = null;
                }
                if (obj == runtimeStateEnum) {
                    TraceEventProcessor.Companion companion = TraceEventProcessor.Companion;
                    companion.getInstance().getStateChangedExceptionEvent().setCurrentTime(String.valueOf(System.currentTimeMillis()));
                    companion.getInstance().getStateChangedExceptionEvent().setErrorCode(aIAskState.stateCode());
                    companion.getInstance().pushStateChangedExceptionEvent();
                }
            }
            if (!(aIAskState2 instanceof NotSupportState) || !(aIAskState instanceof RuntimeState)) {
                if (aIAskState2 != null) {
                    obj2 = aIAskState2.getState();
                }
                if (obj2 != RuntimeState.RuntimeStateEnum.STATE_FINISH || !Intrinsics.areEqual(aIAskState.getState(), (Object) -4)) {
                    C(aIAskState);
                }
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Logger.d("AIAskViewModel", "onCleared", new Object[0]);
        JobKt__JobKt.cancelChildren$default(this.h.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        z(false);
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
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public final void onReferenceResponse(String str, List<? extends Reference> list) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(list, "references");
        A(str);
        ow owVar = this.c;
        owVar.l.clear();
        owVar.l.addAll(list);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public final void onResultResponse(String str, String str2, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(str2, "content");
        ow owVar = this.c;
        if (owVar.c && Intrinsics.areEqual(owVar.i, str)) {
            if (this.j) {
                TraceEventProcessor.Companion companion = TraceEventProcessor.Companion;
                companion.getInstance().getDisplayResultEvent().setFirstWordDuration(System.currentTimeMillis() - companion.getStartAiAskTime());
                this.j = false;
            }
            boolean z3 = !Intrinsics.areEqual(str2, owVar.j.toString());
            String str3 = owVar.g;
            if (str3 != null && !Intrinsics.areEqual(str3, str)) {
                TraceEventProcessor.Companion companion2 = TraceEventProcessor.Companion;
                TraceEventProcessor.ResultResponseEvent resultResponseEvent = companion2.getInstance().getResultResponseEvent();
                String str4 = owVar.g;
                if (str4 == null) {
                    str4 = "";
                }
                resultResponseEvent.setQueryId(str4);
                companion2.getInstance().setPageEndTime(System.currentTimeMillis());
                companion2.getInstance().pushResultResponse();
            }
            A(str);
            StringBuilder sb = owVar.j;
            if (z) {
                if (str2.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    StringsKt__StringBuilderJVMKt.clear(sb);
                }
            }
            sb.append(str2);
            owVar.k = z;
            if (z) {
                owVar.f = true;
                TraceEventProcessor.Companion companion3 = TraceEventProcessor.Companion;
                companion3.getInstance().getDisplayResultEvent().setDurationTime(String.valueOf(System.currentTimeMillis() - companion3.getStartAiAskTime()));
                companion3.getInstance().getDisplayResultEvent().setResultCode(0);
                companion3.getInstance().getDisplayResultEvent().setQueryId(str);
                companion3.getInstance().getDisplayResultEvent().setErrorMessage("");
                companion3.getInstance().pushDisplayResult();
                companion3.setStartAiAskTime(0);
                this.j = true;
            }
            if (z3) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.h, null, null, new c(this, null), 3, null);
            }
        }
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public final void onSnifferAiAskResult(String str, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(bundle, "result");
        Logger.d("AIAskViewModel", "dummy->onSnifferAiAskResult:" + bundle + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + z, new Object[0]);
    }

    @Override // com.oplus.dmp.sdk.aiask.interfaces.DmpAIAskCallback
    public final void onSuggestQueryResponse(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_AI_SEARCH_QUERY_ID);
        Intrinsics.checkNotNullParameter(list, "queries");
        A(str);
        ow owVar = this.c;
        owVar.m.clear();
        owVar.m.addAll(list);
    }

    public final void z(boolean z) {
        Logger.d("AIAskViewModel", "attachOrDetachManager: [" + z + "]", new Object[0]);
        if (z) {
            AIAskManager.Companion.getInstance().registerDmpAIAskCallback(this);
        } else {
            AIAskManager.Companion.getInstance().unregisterDmpAIAskCallback(this);
        }
    }
}
