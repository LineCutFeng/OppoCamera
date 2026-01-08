package androidx.lifecycle;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/*  JADX ERROR: Class process error: JadxRuntimeException
    jadx.core.utils.exceptions.JadxRuntimeException: Code generation error after restart
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:52)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
    	at jadx.core.ProcessClass.process(ProcessClass.java:63)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:87)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:300)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:265)
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0054: CONSTRUCTOR  (r9v1 'r9' androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2) = 
      (r5v0 'liveData' androidx.lifecycle.LiveData<T> A[DONT_INLINE, SKIP_ARG])
      (r1v1 'observer' androidx.lifecycle.Observer A[DONT_INLINE, SKIP_ARG])
     call: androidx.lifecycle.FlowLiveDataConversions$asFlow$1.2.<init>(androidx.lifecycle.LiveData, androidx.lifecycle.Observer):void type: CONSTRUCTOR in method: androidx.lifecycle.FlowLiveDataConversions$asFlow$1.invokeSuspend(java.lang.Object):java.lang.Object, file: classes.dex
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0016: ONE_ARG  (r0v1 'unused' kotlinx.coroutines.Job) = 
      (wrap: kotlinx.coroutines.Job : 0x0000: INVOKE  
      (r0v0 'globalScope' kotlinx.coroutines.GlobalScope)
      (r1v1 'immediate' kotlinx.coroutines.MainCoroutineDispatcher)
      (null kotlinx.coroutines.CoroutineStart)
      (wrap: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1 : 0x0012: CONSTRUCTOR  (r3v0 androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1 A[REMOVE]) = 
      (r4v0 'liveData2' androidx.lifecycle.LiveData<T> A[DONT_INLINE, SKIP_ARG])
      (r6v1 'observer' androidx.lifecycle.Observer<T> A[DONT_INLINE, SKIP_ARG])
      (null kotlin.coroutines.Continuation)
     call: androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2.1.<init>(androidx.lifecycle.LiveData, androidx.lifecycle.Observer, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
      (2 int)
      (null java.lang.Object)
     type: STATIC call: kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2, int, java.lang.Object):kotlinx.coroutines.Job)
     in method: androidx.lifecycle.FlowLiveDataConversions$asFlow$1.2.invoke():void, file: classes.dex
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0009: RETURN  
      (wrap: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1 : 0x0006: CONSTRUCTOR  (r2v1 androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1 A[REMOVE]) = 
      (wrap: androidx.lifecycle.LiveData<T> : 0x0002: IGET  (r0v0 androidx.lifecycle.LiveData<T> A[REMOVE]) = (r1v0 'this' androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1 A[IMMUTABLE_TYPE, THIS]) androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2.1.$this_asFlow androidx.lifecycle.LiveData)
      (wrap: androidx.lifecycle.Observer<T> : 0x0004: IGET  (r1v1 androidx.lifecycle.Observer<T> A[REMOVE]) = (r1v0 'this' androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1 A[IMMUTABLE_TYPE, THIS]) androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2.1.$observer androidx.lifecycle.Observer)
      (r3v0 'continuation' kotlin.coroutines.Continuation<?>)
     call: androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2.1.<init>(androidx.lifecycle.LiveData, androidx.lifecycle.Observer, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
     in method: androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2.1.create(java.lang.Object, kotlin.coroutines.Continuation<?>):kotlin.coroutines.Continuation<kotlin.Unit>, file: classes.dex
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2.1
    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:720)
    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:676)
    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
    	... 15 more
    */
/* compiled from: FlowLiveData.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/channels/ProducerScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", i = {0, 0}, l = {110, 114}, m = "invokeSuspend", n = {"$this$callbackFlow", "observer"}, s = {"L$0", "L$1"})
/* loaded from: classes.dex */
public final class FlowLiveDataConversions$asFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ LiveData<T> $this_asFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: FlowLiveData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
            return new AnonymousClass1(liveData, observer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                liveData.observeForever(observer);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLiveDataConversions$asFlow$1(LiveData<T> liveData, Continuation<? super FlowLiveDataConversions$asFlow$1> continuation) {
        super(2, continuation);
        this.$this_asFlow = liveData;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(ProducerScope producerScope, Object obj) {
        producerScope.mo1583trySendJP2dKIU(obj);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowLiveDataConversions$asFlow$1 flowLiveDataConversions$asFlow$1 = new FlowLiveDataConversions$asFlow$1(this.$this_asFlow, continuation);
        flowLiveDataConversions$asFlow$1.L$0 = obj;
        return flowLiveDataConversions$asFlow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        final Observer observer;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope2 = (ProducerScope) this.L$0;
            observer = new Observer() { // from class: androidx.lifecycle.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    FlowLiveDataConversions$asFlow$1.invokeSuspend$lambda$0(ProducerScope.this, obj2);
                }
            };
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            final LiveData<T> liveData = this.$this_asFlow;
            AnonymousClass1 r6 = new AnonymousClass1(null);
            this.L$0 = producerScope2;
            this.L$1 = observer;
            this.label = 1;
            if (BuildersKt.withContext(immediate, r6, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            producerScope = producerScope2;
        } else if (i == 1) {
            observer = (Observer) this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final LiveData<T> liveData = this.$this_asFlow;
        AnonymousClass2 r9 = new Function0<Unit>() { // from class: androidx.lifecycle.FlowLiveDataConversions$asFlow$1.2

            /* compiled from: FlowLiveData.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1  reason: invalid class name */
            /* loaded from: classes.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(liveData2, observer, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        liveData2.removeObserver(observer);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                GlobalScope globalScope = GlobalScope.INSTANCE;
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                final LiveData<T> liveData2 = liveData;
                final Observer<T> observer = observer;
                Job unused = BuildersKt__Builders_commonKt.launch$default(globalScope, immediate, null, new AnonymousClass1(null), 2, null);
            }
        };
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (ProduceKt.awaitClose(producerScope, r9, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(ProducerScope<? super T> producerScope, Continuation<? super Unit> continuation) {
        return ((FlowLiveDataConversions$asFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
