package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel;
import com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel$special$$inlined$map$1;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageSolutionRatiosViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionRatiosViewBinder$bind$2", f = "CollageSolutionRatiosViewBinder.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class mg4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ kg4 $adapter;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ RecyclerView $rvSolutionList;
    final /* synthetic */ CollageSolutionRatiosViewModel $solutionRatiosViewModel;
    int label;

    /* compiled from: CollageSolutionRatiosViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionRatiosViewBinder$bind$2$1", f = "CollageSolutionRatiosViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ kg4 $adapter;
        final /* synthetic */ RecyclerView $rvSolutionList;
        final /* synthetic */ CollageSolutionRatiosViewModel $solutionRatiosViewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: CollageSolutionRatiosViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionRatiosViewBinder$bind$2$1$1", f = "CollageSolutionRatiosViewBinder.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.mg4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0329a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ kg4 $adapter;
            final /* synthetic */ CollageSolutionRatiosViewModel $solutionRatiosViewModel;
            int label;

            /* compiled from: CollageSolutionRatiosViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.mg4$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0330a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ kg4 f7171a;

                public C0330a(kg4 kg4) {
                    this.f7171a = kg4;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new lg4(this.f7171a, (List) obj, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0329a(CollageSolutionRatiosViewModel collageSolutionRatiosViewModel, kg4 kg4, Continuation<? super C0329a> continuation) {
                super(2, continuation);
                this.$solutionRatiosViewModel = collageSolutionRatiosViewModel;
                this.$adapter = kg4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0329a(this.$solutionRatiosViewModel, this.$adapter, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<List<cg4>> mutableStateFlow = this.$solutionRatiosViewModel.c;
                    C0330a aVar = new C0330a(this.$adapter);
                    this.label = 1;
                    if (mutableStateFlow.collect(aVar, this) == coroutine_suspended) {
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
                return ((C0329a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollageSolutionRatiosViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionRatiosViewBinder$bind$2$1$2", f = "CollageSolutionRatiosViewBinder.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RecyclerView $rvSolutionList;
            final /* synthetic */ CollageSolutionRatiosViewModel $solutionRatiosViewModel;
            int label;

            /* compiled from: CollageSolutionRatiosViewBinder.kt */
            @SourceDebugExtension({"SMAP\nCollageSolutionRatiosViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageSolutionRatiosViewBinder.kt\ncom/oplus/gallery/collagepage/ui/solution/CollageSolutionRatiosViewBinder$bind$2$1$2$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,186:1\n304#2,2:187\n*S KotlinDebug\n*F\n+ 1 CollageSolutionRatiosViewBinder.kt\ncom/oplus/gallery/collagepage/ui/solution/CollageSolutionRatiosViewBinder$bind$2$1$2$1\n*L\n77#1:187,2\n*E\n"})
            /* renamed from: com.oplus.aiunit.vision.mg4$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0331a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ RecyclerView f7172a;

                public C0331a(RecyclerView recyclerView) {
                    this.f7172a = recyclerView;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    int i;
                    if (!((Boolean) obj).booleanValue()) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    this.f7172a.setVisibility(i);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(CollageSolutionRatiosViewModel collageSolutionRatiosViewModel, RecyclerView recyclerView, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$solutionRatiosViewModel = collageSolutionRatiosViewModel;
                this.$rvSolutionList = recyclerView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$solutionRatiosViewModel, this.$rvSolutionList, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CollageSolutionRatiosViewModel$special$$inlined$map$1 collageSolutionRatiosViewModel$special$$inlined$map$1 = this.$solutionRatiosViewModel.e;
                    C0331a aVar = new C0331a(this.$rvSolutionList);
                    this.label = 1;
                    if (collageSolutionRatiosViewModel$special$$inlined$map$1.collect(aVar, this) == coroutine_suspended) {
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

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageSolutionRatiosViewModel collageSolutionRatiosViewModel, kg4 kg4, RecyclerView recyclerView, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$solutionRatiosViewModel = collageSolutionRatiosViewModel;
            this.$adapter = kg4;
            this.$rvSolutionList = recyclerView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$solutionRatiosViewModel, this.$adapter, this.$rvSolutionList, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C0329a(this.$solutionRatiosViewModel, this.$adapter, null), 3, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new b(this.$solutionRatiosViewModel, this.$rvSolutionList, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mg4(LifecycleOwner lifecycleOwner, CollageSolutionRatiosViewModel collageSolutionRatiosViewModel, kg4 kg4, RecyclerView recyclerView, Continuation<? super mg4> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$solutionRatiosViewModel = collageSolutionRatiosViewModel;
        this.$adapter = kg4;
        this.$rvSolutionList = recyclerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mg4(this.$lifecycleOwner, this.$solutionRatiosViewModel, this.$adapter, this.$rvSolutionList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$solutionRatiosViewModel, this.$adapter, this.$rvSolutionList, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, aVar, this) == coroutine_suspended) {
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
        return ((mg4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
