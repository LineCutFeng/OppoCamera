package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.gallery.collagepage.ui.CollageActivity;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: CollageActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.CollageActivity$collectViewState$1", f = "CollageActivity.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class k74 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CollageActivity this$0;

    /* compiled from: CollageActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.CollageActivity$collectViewState$1$1", f = "CollageActivity.kt", i = {}, l = {250}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CollageActivity this$0;

        /* compiled from: CollageActivity.kt */
        /* renamed from: com.oplus.aiunit.vision.k74$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0286a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CollageActivity f6183a;

            public C0286a(CollageActivity collageActivity) {
                this.f6183a = collageActivity;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new j74((CollageViewModel.ExecutingState) obj, this.f6183a, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageActivity collageActivity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = collageActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CollageActivity collageActivity = this.this$0;
                int i2 = CollageActivity.F;
                Flow receiveAsFlow = FlowKt.receiveAsFlow(collageActivity.l0().u);
                C0286a aVar = new C0286a(this.this$0);
                this.label = 1;
                if (receiveAsFlow.collect(aVar, this) == coroutine_suspended) {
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k74(CollageActivity collageActivity, Continuation<? super k74> continuation) {
        super(2, continuation);
        this.this$0 = collageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k74(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CollageActivity collageActivity = this.this$0;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            a aVar = new a(collageActivity, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(collageActivity, state, aVar, this) == coroutine_suspended) {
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
        return ((k74) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
