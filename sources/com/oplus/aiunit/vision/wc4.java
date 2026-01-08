package com.oplus.aiunit.vision;

import android.view.View;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.aiunit.vision.cd4;
import com.oplus.aiunit.vision.hd4;
import com.oplus.gallery.collagepage.ui.widget.PopoutCapsuleProgressView;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollagePopoutAnimationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.popout.CollagePopoutAnimationViewBinder$bind$1", f = "CollagePopoutAnimationViewBinder.kt", i = {}, l = {77, 88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class wc4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollageViewModel $collageViewModel;
    final /* synthetic */ Group $hiddenWhenPopout;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ hd4 $popoutDisturbanceAnimation;
    final /* synthetic */ PopoutCapsuleProgressView $popoutProgress;
    final /* synthetic */ View $view;
    int label;
    final /* synthetic */ bd4 this$0;

    /* compiled from: CollagePopoutAnimationViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.popout.CollagePopoutAnimationViewBinder$bind$1$1", f = "CollagePopoutAnimationViewBinder.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CollageViewModel $collageViewModel;
        final /* synthetic */ Group $hiddenWhenPopout;
        final /* synthetic */ LifecycleOwner $lifecycleOwner;
        final /* synthetic */ hd4 $popoutDisturbanceAnimation;
        final /* synthetic */ PopoutCapsuleProgressView $popoutProgress;
        final /* synthetic */ View $view;
        int label;
        final /* synthetic */ bd4 this$0;

        /* compiled from: CollagePopoutAnimationViewBinder.kt */
        /* renamed from: com.oplus.aiunit.vision.wc4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0529a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ LifecycleOwner f11639a;
            public final /* synthetic */ bd4 b;
            public final /* synthetic */ View c;
            public final /* synthetic */ Group d;
            public final /* synthetic */ PopoutCapsuleProgressView e;
            public final /* synthetic */ hd4 f;

            public C0529a(LifecycleOwner lifecycleOwner, bd4 bd4, View view, Group group, PopoutCapsuleProgressView popoutCapsuleProgressView, hd4 hd4) {
                this.f11639a = lifecycleOwner;
                this.b = bd4;
                this.c = view;
                this.d = group;
                this.e = popoutCapsuleProgressView;
                this.f = hd4;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f11639a), Dispatchers.getMain().getImmediate(), null, new vc4((cd4.a) obj, this.b, this.c, this.d, this.e, this.f, null), 2, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageViewModel collageViewModel, LifecycleOwner lifecycleOwner, bd4 bd4, View view, Group group, PopoutCapsuleProgressView popoutCapsuleProgressView, hd4 hd4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$collageViewModel = collageViewModel;
            this.$lifecycleOwner = lifecycleOwner;
            this.this$0 = bd4;
            this.$view = view;
            this.$hiddenWhenPopout = group;
            this.$popoutProgress = popoutCapsuleProgressView;
            this.$popoutDisturbanceAnimation = hd4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$collageViewModel, this.$lifecycleOwner, this.this$0, this.$view, this.$hiddenWhenPopout, this.$popoutProgress, this.$popoutDisturbanceAnimation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<cd4.a> mutableStateFlow = ((cd4) this.$collageViewModel.o.getValue()).c;
                C0529a aVar = new C0529a(this.$lifecycleOwner, this.this$0, this.$view, this.$hiddenWhenPopout, this.$popoutProgress, this.$popoutDisturbanceAnimation);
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

    /* compiled from: CollagePopoutAnimationViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.popout.CollagePopoutAnimationViewBinder$bind$1$2", f = "CollagePopoutAnimationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ hd4 $popoutDisturbanceAnimation;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hd4 hd4, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$popoutDisturbanceAnimation = hd4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$popoutDisturbanceAnimation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                hd4 hd4 = this.$popoutDisturbanceAnimation;
                hd4.getClass();
                kg8.c("CollagePopoutDisturbanceAnimation", 3, id4.INSTANCE);
                AtomicReference<Boolean> atomicReference = hd4.e;
                Boolean bool = Boolean.FALSE;
                atomicReference.set(bool);
                hd4.f.set(bool);
                hd4.g.set(hd4.a.UNLOADED);
                hd4.b.f();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wc4(LifecycleOwner lifecycleOwner, CollageViewModel collageViewModel, bd4 bd4, View view, Group group, PopoutCapsuleProgressView popoutCapsuleProgressView, hd4 hd4, Continuation<? super wc4> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$collageViewModel = collageViewModel;
        this.this$0 = bd4;
        this.$view = view;
        this.$hiddenWhenPopout = group;
        this.$popoutProgress = popoutCapsuleProgressView;
        this.$popoutDisturbanceAnimation = hd4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wc4(this.$lifecycleOwner, this.$collageViewModel, this.this$0, this.$view, this.$hiddenWhenPopout, this.$popoutProgress, this.$popoutDisturbanceAnimation, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$collageViewModel, this.$lifecycleOwner, this.this$0, this.$view, this.$hiddenWhenPopout, this.$popoutProgress, this.$popoutDisturbanceAnimation, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Lifecycle lifecycle2 = this.$lifecycleOwner.getLifecycle();
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        b bVar = new b(this.$popoutDisturbanceAnimation, null);
        this.label = 2;
        if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle2, state2, bVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wc4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
