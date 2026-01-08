package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: FrequencyFlowExt.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.FrequencyFlowExtKt$outTimeDebounce$1", f = "FrequencyFlowExt.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {80, 186}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "lastEmitTime", "timeoutMillis", "downstream", "values", "lastValue", "lastEmitTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
@SourceDebugExtension({"SMAP\nFrequencyFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/FrequencyFlowExtKt$outTimeDebounce$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/Symbol\n+ 4 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,176:1\n1#2:177\n166#3:178\n55#4,8:179\n*S KotlinDebug\n*F\n+ 1 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/FrequencyFlowExtKt$outTimeDebounce$1\n*L\n80#1:178\n87#1:179,8\n*E\n"})
/* loaded from: classes7.dex */
public final class bc8 extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<Object>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Long> $emitIntervalMillisSelector;
    final /* synthetic */ Flow<Object> $this_outTimeDebounce;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* compiled from: FrequencyFlowExt.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Object> $lastValue;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<Object> objectRef) {
            super(0);
            this.$lastValue = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[outTimeDebounce] immediately emit:" + this.$lastValue.element;
        }
    }

    /* compiled from: FrequencyFlowExt.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.FrequencyFlowExtKt$outTimeDebounce$1$3$1", f = "FrequencyFlowExt.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nFrequencyFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/FrequencyFlowExtKt$outTimeDebounce$1$3$1\n+ 2 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/Symbol\n*L\n1#1,176:1\n166#2:177\n*S KotlinDebug\n*F\n+ 1 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/FrequencyFlowExtKt$outTimeDebounce$1$3$1\n*L\n92#1:177\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowCollector<Object> $downstream;
        final /* synthetic */ Ref.LongRef $lastEmitTime;
        final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
        int label;

        /* compiled from: FrequencyFlowExt.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<Object> $lastValue;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.ObjectRef<Object> objectRef) {
                super(0);
                this.$lastValue = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[outTimeDebounce] onTimeout emit:" + this.$lastValue.element;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FlowCollector<Object> flowCollector, Ref.ObjectRef<Object> objectRef, Ref.LongRef longRef, Continuation<? super b> continuation) {
            super(1, continuation);
            this.$downstream = flowCollector;
            this.$lastValue = objectRef;
            this.$lastEmitTime = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.$downstream, this.$lastValue, this.$lastEmitTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.x("FrequencyFlowExt", 3, new a(this.$lastValue));
                FlowCollector<Object> flowCollector = this.$downstream;
                ge1 ge1 = dc8.f3195a;
                Object obj2 = this.$lastValue.element;
                if (obj2 == ge1) {
                    obj2 = null;
                }
                this.label = 1;
                if (flowCollector.emit(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.$lastEmitTime.element = System.currentTimeMillis();
            this.$lastValue.element = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: FrequencyFlowExt.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.FrequencyFlowExtKt$outTimeDebounce$1$3$2", f = "FrequencyFlowExt.kt", i = {0, 0, 1}, l = {105, 115}, m = "invokeSuspend", n = {"$this$onSuccess_u2dWpGqRn0$iv", "currentTime", "$this$onFailure_u2dWpGqRn0$iv"}, s = {"L$0", "J$0", "L$0"})
    @SourceDebugExtension({"SMAP\nFrequencyFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/FrequencyFlowExtKt$outTimeDebounce$1$3$2\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/Symbol\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n514#2,5:177\n519#2:183\n530#2,4:184\n534#2:190\n166#3:182\n166#3:189\n1#4:188\n*S KotlinDebug\n*F\n+ 1 FrequencyFlowExt.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/FrequencyFlowExtKt$outTimeDebounce$1$3$2\n*L\n99#1:177,5\n99#1:183\n110#1:184,4\n110#1:190\n105#1:182\n115#1:189\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class c extends SuspendLambda implements Function2<ChannelResult<Object>, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowCollector<Object> $downstream;
        final /* synthetic */ Function0<Long> $emitIntervalMillisSelector;
        final /* synthetic */ Ref.LongRef $lastEmitTime;
        final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
        long J$0;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: FrequencyFlowExt.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ long $currentTime;
            final /* synthetic */ Ref.LongRef $lastEmitTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, Ref.LongRef longRef) {
                super(0);
                this.$currentTime = j;
                this.$lastEmitTime = longRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[outTimeDebounce] onSuccess " + this.$currentTime + " -- " + this.$lastEmitTime.element;
            }
        }

        /* compiled from: FrequencyFlowExt.kt */
        /* loaded from: classes7.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ long $currentTime;
            final /* synthetic */ Ref.LongRef $lastEmitTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, Ref.LongRef longRef) {
                super(0);
                this.$currentTime = j;
                this.$lastEmitTime = longRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[outTimeDebounce] outTime emit " + this.$currentTime + " -- " + this.$lastEmitTime.element;
            }
        }

        /* compiled from: FrequencyFlowExt.kt */
        /* renamed from: com.oplus.aiunit.vision.bc8$c$c  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0106c extends Lambda implements Function0<String> {
            public static final C0106c INSTANCE = new C0106c();

            public C0106c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[outTimeDebounce] onFailure";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<Object> objectRef, Ref.LongRef longRef, Function0<Long> function0, FlowCollector<Object> flowCollector, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$lastValue = objectRef;
            this.$lastEmitTime = longRef;
            this.$emitIntervalMillisSelector = function0;
            this.$downstream = flowCollector;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.$lastValue, this.$lastEmitTime, this.$emitIntervalMillisSelector, this.$downstream, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ChannelResult<Object> channelResult, Continuation<? super Unit> continuation) {
            return m47invokeWpGqRn0(channelResult.m1605unboximpl(), continuation);
        }

        /* renamed from: invoke-WpGqRn0  reason: not valid java name */
        public final Object m47invokeWpGqRn0(Object obj, Continuation<? super Unit> continuation) {
            return ((c) create(ChannelResult.m1593boximpl(obj), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, com.oplus.aiunit.vision.ge1] */
        /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x009f  */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                r18 = this;
                r0 = r18
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 3
                java.lang.String r6 = "FrequencyFlowExt"
                r7 = 0
                if (r2 == 0) goto L_0x0035
                if (r2 == r4) goto L_0x0025
                if (r2 != r3) goto L_0x001d
                java.lang.Object r0 = r0.L$1
                kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
                kotlin.ResultKt.throwOnFailure(r19)
                goto L_0x00c5
            L_0x001d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0025:
                long r8 = r0.J$0
                java.lang.Object r2 = r0.L$2
                kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref.LongRef) r2
                java.lang.Object r4 = r0.L$1
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                java.lang.Object r10 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r19)
                goto L_0x0093
            L_0x0035:
                kotlin.ResultKt.throwOnFailure(r19)
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.channels.ChannelResult r2 = (kotlinx.coroutines.channels.ChannelResult) r2
                java.lang.Object r10 = r2.m1605unboximpl()
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r2 = r0.$lastValue
                kotlin.jvm.internal.Ref$LongRef r8 = r0.$lastEmitTime
                kotlin.jvm.functions.Function0<java.lang.Long> r9 = r0.$emitIntervalMillisSelector
                kotlinx.coroutines.flow.FlowCollector<java.lang.Object> r11 = r0.$downstream
                boolean r12 = r10 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
                if (r12 != 0) goto L_0x0097
                r2.element = r10
                long r12 = java.lang.System.currentTimeMillis()
                com.oplus.aiunit.vision.bc8$c$a r14 = new com.oplus.aiunit.vision.bc8$c$a
                r14.<init>(r12, r8)
                com.oplus.aiunit.vision.kg8.x(r6, r5, r14)
                long r14 = r8.element
                long r14 = r12 - r14
                long r14 = java.lang.Math.abs(r14)
                java.lang.Object r9 = r9.invoke()
                java.lang.Number r9 = (java.lang.Number) r9
                long r16 = r9.longValue()
                int r9 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r9 <= 0) goto L_0x0097
                com.oplus.aiunit.vision.bc8$c$b r9 = new com.oplus.aiunit.vision.bc8$c$b
                r9.<init>(r12, r8)
                com.oplus.aiunit.vision.kg8.x(r6, r5, r9)
                com.oplus.aiunit.vision.ge1 r9 = com.oplus.aiunit.vision.dc8.f3195a
                T r14 = r2.element
                if (r14 != r9) goto L_0x007f
                r14 = r7
            L_0x007f:
                r0.L$0 = r10
                r0.L$1 = r2
                r0.L$2 = r8
                r0.J$0 = r12
                r0.label = r4
                java.lang.Object r4 = r11.emit(r14, r0)
                if (r4 != r1) goto L_0x0090
                return r1
            L_0x0090:
                r4 = r2
                r2 = r8
                r8 = r12
            L_0x0093:
                r2.element = r8
                r4.element = r7
            L_0x0097:
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r2 = r0.$lastValue
                kotlinx.coroutines.flow.FlowCollector<java.lang.Object> r4 = r0.$downstream
                boolean r8 = r10 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
                if (r8 == 0) goto L_0x00cc
                java.lang.Throwable r8 = kotlinx.coroutines.channels.ChannelResult.m1597exceptionOrNullimpl(r10)
                if (r8 != 0) goto L_0x00cb
                T r8 = r2.element
                if (r8 == 0) goto L_0x00c6
                com.oplus.aiunit.vision.bc8$c$c r8 = com.oplus.aiunit.vision.bc8.c.C0106c.INSTANCE
                com.oplus.aiunit.vision.kg8.x(r6, r5, r8)
                com.oplus.aiunit.vision.ge1 r5 = com.oplus.aiunit.vision.dc8.f3195a
                T r6 = r2.element
                if (r6 != r5) goto L_0x00b5
                r6 = r7
            L_0x00b5:
                r0.L$0 = r10
                r0.L$1 = r2
                r0.L$2 = r7
                r0.label = r3
                java.lang.Object r0 = r4.emit(r6, r0)
                if (r0 != r1) goto L_0x00c4
                return r1
            L_0x00c4:
                r0 = r2
            L_0x00c5:
                r2 = r0
            L_0x00c6:
                com.oplus.aiunit.vision.ge1 r0 = com.oplus.aiunit.vision.dc8.b
                r2.element = r0
                goto L_0x00cc
            L_0x00cb:
                throw r8
            L_0x00cc:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bc8.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: FrequencyFlowExt.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.FrequencyFlowExtKt$outTimeDebounce$1$values$1", f = "FrequencyFlowExt.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class d extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<Object> $this_outTimeDebounce;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: FrequencyFlowExt.kt */
        /* loaded from: classes7.dex */
        public static final class a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ProducerScope<T> f2305a;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super T> */
            /* JADX WARN: Multi-variable type inference failed */
            public a(ProducerScope<? super T> producerScope) {
                this.f2305a = producerScope;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                Object send = this.f2305a.send(t, continuation);
                if (send == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return send;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Flow<Object> flow, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$this_outTimeDebounce = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.$this_outTimeDebounce, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Object> flow = this.$this_outTimeDebounce;
                a aVar = new a((ProducerScope) this.L$0);
                this.label = 1;
                if (flow.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(ProducerScope<Object> producerScope, Continuation<? super Unit> continuation) {
            return ((d) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bc8(Function0<Long> function0, Flow<Object> flow, Continuation<? super bc8> continuation) {
        super(3, continuation);
        this.$emitIntervalMillisSelector = function0;
        this.$this_outTimeDebounce = flow;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0129 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0132  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
        // Method dump skipped, instructions count: 309
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bc8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, FlowCollector<Object> flowCollector, Continuation<? super Unit> continuation) {
        bc8 bc8 = new bc8(this.$emitIntervalMillisSelector, this.$this_outTimeDebounce, continuation);
        bc8.L$0 = coroutineScope;
        bc8.L$1 = flowCollector;
        return bc8.invokeSuspend(Unit.INSTANCE);
    }
}
