package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: OutputVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.OutputVM$reapplyVideoEffect$1", f = "OutputVM.kt", i = {0}, l = {AnalyticsListener.EVENT_RENDERED_FIRST_FRAME, AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class hne extends SuspendLambda implements Function2<ProducerScope<? super Integer>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<Function1<Integer, Unit>> $effectObserver;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ gme this$0;

    /* compiled from: OutputVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.OutputVM$reapplyVideoEffect$1$2", f = "OutputVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nOutputVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutputVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/OutputVM$reapplyVideoEffect$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1347:1\n1#2:1348\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Function1<Integer, Unit>> $effectObserver;
        int label;
        final /* synthetic */ gme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<Function1<Integer, Unit>> objectRef, gme gme, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$effectObserver = objectRef;
            this.this$0 = gme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$effectObserver, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Integer, Unit> function1 = this.$effectObserver.element;
                if (function1 == null) {
                    return null;
                }
                gme gme = this.this$0;
                int i = gme.q;
                xpa xpa = gme.c;
                if (xpa == null) {
                    return null;
                }
                han.l(xpa, "VideoEditVM/reapplyEffectState", function1);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ ProducerScope<Integer> $$this$callbackFlow;
        final /* synthetic */ Ref.ObjectRef<Function1<Integer, Unit>> $effectObserver;
        final /* synthetic */ gme this$0;

        /* compiled from: OutputVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.OutputVM$reapplyVideoEffect$1$3$1", f = "OutputVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nOutputVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutputVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/OutputVM$reapplyVideoEffect$1$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1347:1\n1#2:1348\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<Function1<Integer, Unit>> $effectObserver;
            int label;
            final /* synthetic */ gme this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.ObjectRef<Function1<Integer, Unit>> objectRef, gme gme, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$effectObserver = objectRef;
                this.this$0 = gme;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$effectObserver, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Integer, Unit> function1 = this.$effectObserver.element;
                    if (function1 != null) {
                        gme gme = this.this$0;
                        int i = gme.q;
                        xpa xpa = gme.c;
                        if (xpa != null) {
                            xpa.h("VideoEditVM/reapplyEffectState", function1);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super java.lang.Integer> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ProducerScope<? super Integer> producerScope, Ref.ObjectRef<Function1<Integer, Unit>> objectRef, gme gme) {
            super(0);
            this.$$this$callbackFlow = producerScope;
            this.$effectObserver = objectRef;
            this.this$0 = gme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("OutputVM", 3, "reapplyVideoEffect, callbackFlow is closed");
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.$$this$callbackFlow, tfj.i(Dispatchers.INSTANCE), null, new a(this.$effectObserver, this.this$0, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hne(Ref.ObjectRef<Function1<Integer, Unit>> objectRef, gme gme, Continuation<? super hne> continuation) {
        super(2, continuation);
        this.$effectObserver = objectRef;
        this.this$0 = gme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        hne hne = new hne(this.$effectObserver, this.this$0, continuation);
        hne.L$0 = obj;
        return hne;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.oplus.aiunit.vision.hne$a, T] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = (ProducerScope) this.L$0;
            this.$effectObserver.element = new a(producerScope);
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            b bVar = new b(this.$effectObserver, this.this$0, null);
            this.L$0 = producerScope;
            this.label = 1;
            if (BuildersKt.withContext(i2, bVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c cVar = new c(producerScope, this.$effectObserver, this.this$0);
        this.L$0 = null;
        this.label = 2;
        if (ProduceKt.awaitClose(producerScope, cVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(ProducerScope<? super Integer> producerScope, Continuation<? super Unit> continuation) {
        return ((hne) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ProducerScope<Integer> $$this$callbackFlow;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super java.lang.Integer> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProducerScope<? super Integer> producerScope) {
            super(1);
            this.$$this$callbackFlow = producerScope;
        }

        public final void invoke(int i) {
            mq.b("reapplyVideoEffect, effectState = ", i, "OutputVM", 3);
            if (i == 1) {
                this.$$this$callbackFlow.mo1583trySendJP2dKIU(Integer.valueOf(i));
                SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }
}
