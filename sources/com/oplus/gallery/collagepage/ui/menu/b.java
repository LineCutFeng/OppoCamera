package com.oplus.gallery.collagepage.ui.menu;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.aiunit.vision.ea4;
import com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: CollageFloatActionBarViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder$bind$2", f = "CollageFloatActionBarViewBinder.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $actionBarContainer;
    final /* synthetic */ CollageFloatActionBarViewBinder.FloatActionBarAdapter $adapter;
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ View $presentationView;
    final /* synthetic */ CollageFloatActionBarViewBinder.b $toolBarAnimation;
    final /* synthetic */ ea4 $viewModel;
    final /* synthetic */ Function0<Rect> $windowBounds;
    int label;
    final /* synthetic */ CollageFloatActionBarViewBinder this$0;

    /* compiled from: CollageFloatActionBarViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder$bind$2$1", f = "CollageFloatActionBarViewBinder.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ View $actionBarContainer;
        final /* synthetic */ CollageFloatActionBarViewBinder.FloatActionBarAdapter $adapter;
        final /* synthetic */ Fragment $fragment;
        final /* synthetic */ View $presentationView;
        final /* synthetic */ CollageFloatActionBarViewBinder.b $toolBarAnimation;
        final /* synthetic */ ea4 $viewModel;
        final /* synthetic */ Function0<Rect> $windowBounds;
        int label;
        final /* synthetic */ CollageFloatActionBarViewBinder this$0;

        /* compiled from: CollageFloatActionBarViewBinder.kt */
        /* renamed from: com.oplus.gallery.collagepage.ui.menu.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0738a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CollageFloatActionBarViewBinder.b f13851a;
            public final /* synthetic */ Fragment b;
            public final /* synthetic */ View c;
            public final /* synthetic */ CollageFloatActionBarViewBinder d;
            public final /* synthetic */ View e;
            public final /* synthetic */ CollageFloatActionBarViewBinder.FloatActionBarAdapter f;
            public final /* synthetic */ Function0<Rect> g;

            public C0738a(CollageFloatActionBarViewBinder.b bVar, Fragment fragment, View view, CollageFloatActionBarViewBinder collageFloatActionBarViewBinder, View view2, CollageFloatActionBarViewBinder.FloatActionBarAdapter floatActionBarAdapter, Function0<Rect> function0) {
                this.f13851a = bVar;
                this.b = fragment;
                this.c = view;
                this.d = collageFloatActionBarViewBinder;
                this.e = view2;
                this.f = floatActionBarAdapter;
                this.g = function0;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new a((ea4.b) obj, this.f13851a, this.b, this.c, this.d, this.e, this.f, this.g, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ea4 ea4, CollageFloatActionBarViewBinder.b bVar, Fragment fragment, View view, CollageFloatActionBarViewBinder collageFloatActionBarViewBinder, View view2, CollageFloatActionBarViewBinder.FloatActionBarAdapter floatActionBarAdapter, Function0<Rect> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$viewModel = ea4;
            this.$toolBarAnimation = bVar;
            this.$fragment = fragment;
            this.$presentationView = view;
            this.this$0 = collageFloatActionBarViewBinder;
            this.$actionBarContainer = view2;
            this.$adapter = floatActionBarAdapter;
            this.$windowBounds = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$viewModel, this.$toolBarAnimation, this.$fragment, this.$presentationView, this.this$0, this.$actionBarContainer, this.$adapter, this.$windowBounds, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ea4.b> stateFlow = this.$viewModel.j;
                C0738a aVar = new C0738a(this.$toolBarAnimation, this.$fragment, this.$presentationView, this.this$0, this.$actionBarContainer, this.$adapter, this.$windowBounds);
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Fragment fragment, ea4 ea4, CollageFloatActionBarViewBinder.b bVar, View view, CollageFloatActionBarViewBinder collageFloatActionBarViewBinder, View view2, CollageFloatActionBarViewBinder.FloatActionBarAdapter floatActionBarAdapter, Function0<Rect> function0, Continuation<? super b> continuation) {
        super(2, continuation);
        this.$fragment = fragment;
        this.$viewModel = ea4;
        this.$toolBarAnimation = bVar;
        this.$presentationView = view;
        this.this$0 = collageFloatActionBarViewBinder;
        this.$actionBarContainer = view2;
        this.$adapter = floatActionBarAdapter;
        this.$windowBounds = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.$fragment, this.$viewModel, this.$toolBarAnimation, this.$presentationView, this.this$0, this.$actionBarContainer, this.$adapter, this.$windowBounds, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$fragment.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$viewModel, this.$toolBarAnimation, this.$fragment, this.$presentationView, this.this$0, this.$actionBarContainer, this.$adapter, this.$windowBounds, null);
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
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
