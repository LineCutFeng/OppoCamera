package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d80;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Event;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Reason;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: AiLightingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingVM$startAiLightLogic$1", f = "AiLightingVM.kt", i = {}, l = {392}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class n80 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow<Event> $stateFlow;
    int label;
    final /* synthetic */ d80 this$0;

    /* compiled from: AiLightingVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingVM$startAiLightLogic$1$1", f = "AiLightingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function3<FlowCollector<? super Event>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ d80 this$0;

        /* compiled from: AiLightingVM.kt */
        /* renamed from: com.oplus.aiunit.vision.n80$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0347a extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ d80 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0347a(d80 d80) {
                super(1);
                this.this$0 = d80;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (!z) {
                    this.this$0.k = Reason.NETWORK_DISCONNECT;
                }
                this.this$0.m.a(Event.EVENT_MARKED_ERROR);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d80 d80, Continuation<? super a> continuation) {
            super(3, continuation);
            this.this$0 = d80;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (((Throwable) this.L$0) instanceof d80.a) {
                    d80 d80 = this.this$0;
                    if (d80.k == Reason.NETWORK_ERROR) {
                        C0347a aVar = new C0347a(d80);
                        d80.getClass();
                        Job unused = BuildersKt__Builders_commonKt.launch$default(d80, null, null, new j80(aVar, null), 3, null);
                    } else {
                        d80.m.a(Event.EVENT_MARKED_ERROR);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(FlowCollector<? super Event> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            a aVar = new a(this.this$0, continuation);
            aVar.L$0 = th;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AiLightingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d80 f7482a;

        public b(d80 d80) {
            this.f7482a = d80;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.f7482a.m.a((Event) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.flow.Flow<? extends com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Event> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n80(d80 d80, Flow<? extends Event> flow, Continuation<? super n80> continuation) {
        super(2, continuation);
        this.this$0 = d80;
        this.$stateFlow = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n80(this.this$0, this.$stateFlow, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            d80 d80 = this.this$0;
            d80.k = null;
            Flow onCompletion = FlowKt.onCompletion(this.$stateFlow, new a(d80, null));
            b bVar = new b(this.this$0);
            this.label = 1;
            if (onCompletion.collect(bVar, this) == coroutine_suspended) {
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
        return ((n80) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
