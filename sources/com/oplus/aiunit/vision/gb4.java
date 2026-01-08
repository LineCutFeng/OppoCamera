package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.coui.appcompat.button.COUIButton;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: CollageLivePhotoToolViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageLivePhotoToolViewBinder$bind$1", f = "CollageLivePhotoToolViewBinder.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class gb4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ COUIButton $btnLivePlayMode;
    final /* synthetic */ View $btnLivePlayPreview;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ pb4 $viewModel;
    int label;

    /* compiled from: CollageLivePhotoToolViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageLivePhotoToolViewBinder$bind$1$1", f = "CollageLivePhotoToolViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ COUIButton $btnLivePlayMode;
        final /* synthetic */ View $btnLivePlayPreview;
        final /* synthetic */ pb4 $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: CollageLivePhotoToolViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageLivePhotoToolViewBinder$bind$1$1$1", f = "CollageLivePhotoToolViewBinder.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.gb4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0202a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ COUIButton $btnLivePlayMode;
            final /* synthetic */ pb4 $viewModel;
            int label;

            /* compiled from: CollageLivePhotoToolViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gb4$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0203a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ COUIButton f4502a;

                public C0203a(COUIButton cOUIButton) {
                    this.f4502a = cOUIButton;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new fb4(this.f4502a, ((Number) obj).intValue(), null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0202a(pb4 pb4, COUIButton cOUIButton, Continuation<? super C0202a> continuation) {
                super(2, continuation);
                this.$viewModel = pb4;
                this.$btnLivePlayMode = cOUIButton;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0202a(this.$viewModel, this.$btnLivePlayMode, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<Integer> mutableStateFlow = this.$viewModel.c;
                    C0203a aVar = new C0203a(this.$btnLivePlayMode);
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
                return ((C0202a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollageLivePhotoToolViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageLivePhotoToolViewBinder$bind$1$1$2", f = "CollageLivePhotoToolViewBinder.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ COUIButton $btnLivePlayMode;
            final /* synthetic */ View $btnLivePlayPreview;
            final /* synthetic */ pb4 $viewModel;
            int label;

            /* compiled from: CollageLivePhotoToolViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gb4$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0204a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f4503a;
                public final /* synthetic */ COUIButton b;

                public C0204a(View view, COUIButton cOUIButton) {
                    this.f4503a = view;
                    this.b = cOUIButton;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new hb4(this.f4503a, ((Boolean) obj).booleanValue(), this.b, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(pb4 pb4, View view, COUIButton cOUIButton, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$viewModel = pb4;
                this.$btnLivePlayPreview = view;
                this.$btnLivePlayMode = cOUIButton;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$viewModel, this.$btnLivePlayPreview, this.$btnLivePlayMode, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> stateFlow = this.$viewModel.f;
                    C0204a aVar = new C0204a(this.$btnLivePlayPreview, this.$btnLivePlayMode);
                    this.label = 1;
                    if (stateFlow.collect(aVar, this) == coroutine_suspended) {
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
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollageLivePhotoToolViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageLivePhotoToolViewBinder$bind$1$1$3", f = "CollageLivePhotoToolViewBinder.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ pb4 $viewModel;
            int label;

            /* compiled from: CollageLivePhotoToolViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.gb4$a$c$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0205a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ pb4 f4504a;

                public C0205a(pb4 pb4) {
                    this.f4504a = pb4;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new ib4(((Boolean) obj).booleanValue(), this.f4504a, null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(pb4 pb4, Continuation<? super c> continuation) {
                super(2, continuation);
                this.$viewModel = pb4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.$viewModel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    pb4 pb4 = this.$viewModel;
                    MutableStateFlow mutableStateFlow = pb4.g;
                    C0205a aVar = new C0205a(pb4);
                    this.label = 1;
                    if (mutableStateFlow.collect(aVar, this) == coroutine_suspended) {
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
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pb4 pb4, COUIButton cOUIButton, View view, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$viewModel = pb4;
            this.$btnLivePlayMode = cOUIButton;
            this.$btnLivePlayPreview = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$viewModel, this.$btnLivePlayMode, this.$btnLivePlayPreview, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C0202a(this.$viewModel, this.$btnLivePlayMode, null), 3, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new b(this.$viewModel, this.$btnLivePlayPreview, this.$btnLivePlayMode, null), 3, null);
                Job unused3 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new c(this.$viewModel, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gb4(LifecycleOwner lifecycleOwner, pb4 pb4, COUIButton cOUIButton, View view, Continuation<? super gb4> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$viewModel = pb4;
        this.$btnLivePlayMode = cOUIButton;
        this.$btnLivePlayPreview = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new gb4(this.$lifecycleOwner, this.$viewModel, this.$btnLivePlayMode, this.$btnLivePlayPreview, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$viewModel, this.$btnLivePlayMode, this.$btnLivePlayPreview, null);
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
        return ((gb4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
