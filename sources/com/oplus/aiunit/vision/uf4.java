package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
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

/* compiled from: CollagePresentationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.presention.CollagePresentationViewBinder$bind$2", f = "CollagePresentationViewBinder.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class uf4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ EffectiveAnimationView $presentationView;
    final /* synthetic */ xf4 $presentationViewMode;
    int label;
    final /* synthetic */ wf4 this$0;

    /* compiled from: CollagePresentationViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.presention.CollagePresentationViewBinder$bind$2$1", f = "CollagePresentationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EffectiveAnimationView $presentationView;
        final /* synthetic */ xf4 $presentationViewMode;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ wf4 this$0;

        /* compiled from: CollagePresentationViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.presention.CollagePresentationViewBinder$bind$2$1$1", f = "CollagePresentationViewBinder.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.uf4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0484a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ EffectiveAnimationView $presentationView;
            final /* synthetic */ xf4 $presentationViewMode;
            int label;
            final /* synthetic */ wf4 this$0;

            /* compiled from: CollagePresentationViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.uf4$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0485a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ wf4 f10782a;
                public final /* synthetic */ EffectiveAnimationView b;

                public C0485a(wf4 wf4, EffectiveAnimationView effectiveAnimationView) {
                    this.f10782a = wf4;
                    this.b = effectiveAnimationView;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    boolean z;
                    boolean z2 = true;
                    if (((Configs.PresentationView) obj) == Configs.PresentationView.DetailView) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.f10782a.getClass();
                    EffectiveAnimationView effectiveAnimationView = this.b;
                    if (effectiveAnimationView.getVisibility() != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        kg8.z("CollagePresentationView", null, new tf4(z));
                        if (z) {
                            effectiveAnimationView.setMinFrame(0);
                            effectiveAnimationView.setMaxFrame(29);
                            effectiveAnimationView.setFrame(0);
                        } else {
                            effectiveAnimationView.setMaxFrame(59);
                            effectiveAnimationView.setMinFrame(30);
                            effectiveAnimationView.setFrame(30);
                        }
                        effectiveAnimationView.playAnimation();
                    }
                    effectiveAnimationView.playAnimation();
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0484a(xf4 xf4, wf4 wf4, EffectiveAnimationView effectiveAnimationView, Continuation<? super C0484a> continuation) {
                super(2, continuation);
                this.$presentationViewMode = xf4;
                this.this$0 = wf4;
                this.$presentationView = effectiveAnimationView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0484a(this.$presentationViewMode, this.this$0, this.$presentationView, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<Configs.PresentationView> mutableStateFlow = this.$presentationViewMode.b;
                    C0485a aVar = new C0485a(this.this$0, this.$presentationView);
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
                return ((C0484a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CollagePresentationViewBinder.kt */
        @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.presention.CollagePresentationViewBinder$bind$2$1$2", f = "CollagePresentationViewBinder.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ EffectiveAnimationView $presentationView;
            final /* synthetic */ xf4 $presentationViewMode;
            int label;

            /* compiled from: CollagePresentationViewBinder.kt */
            /* renamed from: com.oplus.aiunit.vision.uf4$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0486a<T> implements FlowCollector {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ EffectiveAnimationView f10783a;

                public C0486a(EffectiveAnimationView effectiveAnimationView) {
                    this.f10783a = effectiveAnimationView;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new vf4(this.f10783a, ((Boolean) obj).booleanValue(), null), continuation);
                    if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return withContext;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(xf4 xf4, EffectiveAnimationView effectiveAnimationView, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$presentationViewMode = xf4;
                this.$presentationView = effectiveAnimationView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$presentationViewMode, this.$presentationView, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<Boolean> mutableStateFlow = this.$presentationViewMode.c;
                    C0486a aVar = new C0486a(this.$presentationView);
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
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xf4 xf4, wf4 wf4, EffectiveAnimationView effectiveAnimationView, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$presentationViewMode = xf4;
            this.this$0 = wf4;
            this.$presentationView = effectiveAnimationView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$presentationViewMode, this.this$0, this.$presentationView, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C0484a(this.$presentationViewMode, this.this$0, this.$presentationView, null), 3, null);
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new b(this.$presentationViewMode, this.$presentationView, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uf4(LifecycleOwner lifecycleOwner, xf4 xf4, wf4 wf4, EffectiveAnimationView effectiveAnimationView, Continuation<? super uf4> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$presentationViewMode = xf4;
        this.this$0 = wf4;
        this.$presentationView = effectiveAnimationView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uf4(this.$lifecycleOwner, this.$presentationViewMode, this.this$0, this.$presentationView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$presentationViewMode, this.this$0, this.$presentationView, null);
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
        return ((uf4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
