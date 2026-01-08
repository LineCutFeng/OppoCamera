package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.aiunit.vision.vg4;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageSolutionTypeViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionTypeViewBinder$bind$2", f = "CollageSolutionTypeViewBinder.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class tg4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ sg4 $solutionTypeViewAdapter;
    final /* synthetic */ vg4 $solutionTypeViewModel;
    int label;

    /* compiled from: CollageSolutionTypeViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionTypeViewBinder$bind$2$1", f = "CollageSolutionTypeViewBinder.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ sg4 $solutionTypeViewAdapter;
        final /* synthetic */ vg4 $solutionTypeViewModel;
        int label;

        /* compiled from: CollageSolutionTypeViewBinder.kt */
        /* renamed from: com.oplus.aiunit.vision.tg4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0474a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ sg4 f10340a;

            public C0474a(sg4 sg4) {
                this.f10340a = sg4;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                List<vg4.a> list = (List) obj;
                sg4 sg4 = this.f10340a;
                sg4.getClass();
                Intrinsics.checkNotNullParameter(list, "data");
                sg4.f9917a = list;
                sg4.notifyDataSetChanged();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vg4 vg4, sg4 sg4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$solutionTypeViewModel = vg4;
            this.$solutionTypeViewAdapter = sg4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$solutionTypeViewModel, this.$solutionTypeViewAdapter, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<List<vg4.a>> mutableStateFlow = this.$solutionTypeViewModel.c;
                C0474a aVar = new C0474a(this.$solutionTypeViewAdapter);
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tg4(LifecycleOwner lifecycleOwner, vg4 vg4, sg4 sg4, Continuation<? super tg4> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$solutionTypeViewModel = vg4;
        this.$solutionTypeViewAdapter = sg4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tg4(this.$lifecycleOwner, this.$solutionTypeViewModel, this.$solutionTypeViewAdapter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$solutionTypeViewModel, this.$solutionTypeViewAdapter, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, aVar, this) == coroutine_suspended) {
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
        return ((tg4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
