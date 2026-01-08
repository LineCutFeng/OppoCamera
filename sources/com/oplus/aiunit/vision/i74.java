package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.gallery.collagepage.ui.CollageActivity;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.CollageActivity$collageFragmentState$1", f = "CollageActivity.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class i74 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CollageActivity this$0;

    /* compiled from: CollageActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.CollageActivity$collageFragmentState$1$1", f = "CollageActivity.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CollageActivity this$0;

        /* compiled from: CollageActivity.kt */
        /* renamed from: com.oplus.aiunit.vision.i74$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0244a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CollageActivity f5376a;

            public C0244a(CollageActivity collageActivity) {
                this.f5376a = collageActivity;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new h74(this.f5376a, (CollageViewModel.FragmentState) obj, null), continuation);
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
                MutableStateFlow<CollageViewModel.FragmentState> mutableStateFlow = collageActivity.l0().v;
                C0244a aVar = new C0244a(this.this$0);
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
    public i74(CollageActivity collageActivity, Continuation<? super i74> continuation) {
        super(2, continuation);
        this.this$0 = collageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i74(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CollageActivity collageActivity = this.this$0;
            Lifecycle.State state = Lifecycle.State.CREATED;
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
        return ((i74) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
