package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageColorListAdapter;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsAdapter;
import com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsViewBinder;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import java.util.List;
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

/* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsViewBinder$bind$3", f = "CollageDetailsMenuBoundsViewBinder.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class y74 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollageDetailsMenuBoundsAdapter $boundsAdapter;
    final /* synthetic */ EditorLinearListView $boundsListView;
    final /* synthetic */ CollageColorListAdapter $colorAdapter;
    final /* synthetic */ List<oj1> $colorList;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ CollageDetailsMenuBoundsViewModel $viewModel;
    int label;
    final /* synthetic */ CollageDetailsMenuBoundsViewBinder this$0;

    /* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.details.bounds.CollageDetailsMenuBoundsViewBinder$bind$3$1", f = "CollageDetailsMenuBoundsViewBinder.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CollageDetailsMenuBoundsAdapter $boundsAdapter;
        final /* synthetic */ EditorLinearListView $boundsListView;
        final /* synthetic */ CollageColorListAdapter $colorAdapter;
        final /* synthetic */ List<oj1> $colorList;
        final /* synthetic */ CollageDetailsMenuBoundsViewModel $viewModel;
        int label;
        final /* synthetic */ CollageDetailsMenuBoundsViewBinder this$0;

        /* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
        /* renamed from: com.oplus.aiunit.vision.y74$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0582a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CollageColorListAdapter f12438a;
            public final /* synthetic */ List<oj1> b;
            public final /* synthetic */ CollageDetailsMenuBoundsViewBinder c;
            public final /* synthetic */ CollageDetailsMenuBoundsAdapter d;
            public final /* synthetic */ EditorLinearListView e;

            public C0582a(CollageColorListAdapter collageColorListAdapter, List<oj1> list, CollageDetailsMenuBoundsViewBinder collageDetailsMenuBoundsViewBinder, CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter, EditorLinearListView editorLinearListView) {
                this.f12438a = collageColorListAdapter;
                this.b = list;
                this.c = collageDetailsMenuBoundsViewBinder;
                this.d = collageDetailsMenuBoundsAdapter;
                this.e = editorLinearListView;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new x74(this.f12438a, (CollageDetailsMenuBoundsViewModel.c) obj, this.b, this.c, this.d, this.e, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel, CollageColorListAdapter collageColorListAdapter, List<oj1> list, CollageDetailsMenuBoundsViewBinder collageDetailsMenuBoundsViewBinder, CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter, EditorLinearListView editorLinearListView, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$viewModel = collageDetailsMenuBoundsViewModel;
            this.$colorAdapter = collageColorListAdapter;
            this.$colorList = list;
            this.this$0 = collageDetailsMenuBoundsViewBinder;
            this.$boundsAdapter = collageDetailsMenuBoundsAdapter;
            this.$boundsListView = editorLinearListView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$viewModel, this.$colorAdapter, this.$colorList, this.this$0, this.$boundsAdapter, this.$boundsListView, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<CollageDetailsMenuBoundsViewModel.c> mutableStateFlow = this.$viewModel.c;
                C0582a aVar = new C0582a(this.$colorAdapter, this.$colorList, this.this$0, this.$boundsAdapter, this.$boundsListView);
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
    public y74(LifecycleOwner lifecycleOwner, CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel, CollageColorListAdapter collageColorListAdapter, List<oj1> list, CollageDetailsMenuBoundsViewBinder collageDetailsMenuBoundsViewBinder, CollageDetailsMenuBoundsAdapter collageDetailsMenuBoundsAdapter, EditorLinearListView editorLinearListView, Continuation<? super y74> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$viewModel = collageDetailsMenuBoundsViewModel;
        this.$colorAdapter = collageColorListAdapter;
        this.$colorList = list;
        this.this$0 = collageDetailsMenuBoundsViewBinder;
        this.$boundsAdapter = collageDetailsMenuBoundsAdapter;
        this.$boundsListView = editorLinearListView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y74(this.$lifecycleOwner, this.$viewModel, this.$colorAdapter, this.$colorList, this.this$0, this.$boundsAdapter, this.$boundsListView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.$lifecycleOwner.getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            a aVar = new a(this.$viewModel, this.$colorAdapter, this.$colorList, this.this$0, this.$boundsAdapter, this.$boundsListView, null);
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
        return ((y74) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
