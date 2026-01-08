package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import java.util.List;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: CollageSolutionViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionViewBinder$bind$2", f = "CollageSolutionViewBinder.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class fh4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ xg4 $adapter;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ lh4 $solutionViewModel;
    int label;

    /* compiled from: CollageSolutionViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionViewBinder$bind$2$1", f = "CollageSolutionViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ xg4 $adapter;
        final /* synthetic */ lh4 $solutionViewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: CollageSolutionViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionViewBinder$bind$2$1$1", f = "CollageSolutionViewBinder.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.fh4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0184a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ xg4 $adapter;
            final /* synthetic */ lh4 $solutionViewModel;
            int label;

            /* compiled from: CollageSolutionViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.fh4$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0185a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ xg4 f4133a;

                public C0185a(xg4 xg4) {
                    this.f4133a = xg4;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new eh4(this.f4133a, (List) obj, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0184a(lh4 lh4, xg4 xg4, Continuation<? super C0184a> continuation) {
                super(2, continuation);
                this.$solutionViewModel = lh4;
                this.$adapter = xg4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0184a(this.$solutionViewModel, this.$adapter, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow<List<qg4>> flow = this.$solutionViewModel.f;
                    C0185a aVar = new C0185a(this.$adapter);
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

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0184a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(lh4 lh4, xg4 xg4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$solutionViewModel = lh4;
            this.$adapter = xg4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$solutionViewModel, this.$adapter, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Job unused = BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new C0184a(this.$solutionViewModel, this.$adapter, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fh4(LifecycleOwner lifecycleOwner, lh4 lh4, xg4 xg4, Continuation<? super fh4> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$solutionViewModel = lh4;
        this.$adapter = xg4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fh4(this.$lifecycleOwner, this.$solutionViewModel, this.$adapter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$solutionViewModel, this.$adapter, null);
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
        return ((fh4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
