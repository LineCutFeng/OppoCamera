package com.oplus.aiunit.vision;

import com.oplus.aiunit.slowmotion.request.SlowMotionRequest;
import com.oplus.aiunit.vision.go0;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.selects.OnTimeoutKt;
import kotlinx.coroutines.selects.SelectImplementation;

/* compiled from: AlgoRequester.kt */
@DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.algo.AlgoRequester$exec$2", f = "AlgoRequester.kt", i = {0, 0, 1}, l = {139, 153}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u241", "outputSplitDir", "requests"}, s = {"L$1", "L$2", "L$1"})
/* loaded from: classes10.dex */
public final class ho0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $inputFilePath;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ go0 this$0;

    /* compiled from: AlgoRequester.kt */
    @DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.algo.AlgoRequester$exec$2$1$1", f = "AlgoRequester.kt", i = {}, l = {356}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAlgoRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlgoRequester.kt\ncom/oplus/gallery/plugins/slowmotion/algo/AlgoRequester$exec$2$1$1\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,348:1\n55#2,8:349\n*S KotlinDebug\n*F\n+ 1 AlgoRequester.kt\ncom/oplus/gallery/plugins/slowmotion/algo/AlgoRequester$exec$2$1$1\n*L\n154#1:349,8\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ List<SlowMotionRequest> $requests;
        final /* synthetic */ long $sliceTimeout;
        final /* synthetic */ CoroutineScope $this_runCatching;
        int label;
        final /* synthetic */ go0 this$0;

        /* compiled from: AlgoRequester.kt */
        @DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.algo.AlgoRequester$exec$2$1$1$1$1", f = "AlgoRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.ho0$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0238a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<SlowMotionRequest> $requests;
            int label;
            final /* synthetic */ go0 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0238a(go0 go0, List<SlowMotionRequest> list, Continuation<? super C0238a> continuation) {
                super(2, continuation);
                this.this$0 = go0;
                this.$requests = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0238a(this.this$0, this.$requests, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    go0 go0 = this.this$0;
                    go0.k.createSlowMotion(this.$requests, go0.o);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0238a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: AlgoRequester.kt */
        @DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.algo.AlgoRequester$exec$2$1$1$1$2", f = "AlgoRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            int label;

            public b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((b) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: AlgoRequester.kt */
        @DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.algo.AlgoRequester$exec$2$1$1$1$3", f = "AlgoRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class c extends SuspendLambda implements Function1<Continuation<?>, Object> {
            int label;

            public c(Continuation<? super c> continuation) {
                super(1, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new c(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new go0.b("algo timeout.");
            }

            public final Object invoke(Continuation<?> continuation) {
                return ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(go0 go0, CoroutineScope coroutineScope, long j, List<SlowMotionRequest> list, Continuation<? super a> continuation) {
            super(1, continuation);
            this.this$0 = go0;
            this.$this_runCatching = coroutineScope;
            this.$sliceTimeout = j;
            this.$requests = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.this$0, this.$this_runCatching, this.$sliceTimeout, this.$requests, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = this.$this_runCatching;
                long j = this.$sliceTimeout;
                List<SlowMotionRequest> list = this.$requests;
                go0 go0 = this.this$0;
                SelectImplementation selectImplementation = new SelectImplementation(getContext());
                selectImplementation.invoke(BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getDefault(), null, new C0238a(go0, list, null), 2, null).getOnAwait(), new b(null));
                OnTimeoutKt.onTimeout(selectImplementation, (long) (((((float) list.size()) * 0.2f) + ((float) 1)) * ((float) j)), new c(null));
                this.label = 1;
                if (selectImplementation.doSelect(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (this.this$0.l.c == 0) {
                cj0.c("AlgoRequester", "exec, success");
                return Boxing.boxBoolean(true);
            }
            throw new go0.a("algo is not finish,but return.");
        }

        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlgoRequester.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<SlowMotionRequest, CharSequence> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final CharSequence invoke(SlowMotionRequest slowMotionRequest) {
            Intrinsics.checkNotNullParameter(slowMotionRequest, "it");
            return slowMotionRequest.getClipIndex() + FileHighlighter.PARAMS_DIVIDER + slowMotionRequest.getRequestId();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ho0(String str, go0 go0, Continuation<? super ho0> continuation) {
        super(2, continuation);
        this.$inputFilePath = str;
        this.this$0 = go0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ho0 ho0 = new ho0(this.$inputFilePath, this.this$0, continuation);
        ho0.L$0 = obj;
        return ho0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x017c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
        // Method dump skipped, instructions count: 389
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ho0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((ho0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
