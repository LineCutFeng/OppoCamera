package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.oplus.aiunit.vision.z84;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageExportViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.export.CollageExportViewBinder$bind$3", f = "CollageExportViewBinder.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class v84 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1<Boolean, Unit> $finishShelf;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ dk8 $notificationDisplayManager;
    final /* synthetic */ Function2<qlc, Uri, Unit> $onExportSuccess;
    final /* synthetic */ z84 $viewModel;
    int label;
    final /* synthetic */ x84 this$0;

    /* compiled from: CollageExportViewBinder.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.ui.export.CollageExportViewBinder$bind$3$1", f = "CollageExportViewBinder.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Function1<Boolean, Unit> $finishShelf;
        final /* synthetic */ dk8 $notificationDisplayManager;
        final /* synthetic */ Function2<qlc, Uri, Unit> $onExportSuccess;
        final /* synthetic */ z84 $viewModel;
        int label;
        final /* synthetic */ x84 this$0;

        /* compiled from: CollageExportViewBinder.kt */
        /* renamed from: com.oplus.aiunit.vision.v84$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0510a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ x84 f11131a;
            public final /* synthetic */ Activity b;
            public final /* synthetic */ z84 c;
            public final /* synthetic */ Function2<qlc, Uri, Unit> d;
            public final /* synthetic */ Function1<Boolean, Unit> e;
            public final /* synthetic */ dk8 f;

            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.qlc, ? super android.net.Uri, kotlin.Unit> */
            /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            public C0510a(x84 x84, Activity activity, z84 z84, Function2<? super qlc, ? super Uri, Unit> function2, Function1<? super Boolean, Unit> function1, dk8 dk8) {
                this.f11131a = x84;
                this.b = activity;
                this.c = z84;
                this.d = function2;
                this.e = function1;
                this.f = dk8;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new u84(this.f11131a, this.b, this.c, (z84.a) obj, this.d, this.e, this.f, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.qlc, ? super android.net.Uri, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(z84 z84, x84 x84, Activity activity, Function2<? super qlc, ? super Uri, Unit> function2, Function1<? super Boolean, Unit> function1, dk8 dk8, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$viewModel = z84;
            this.this$0 = x84;
            this.$activity = activity;
            this.$onExportSuccess = function2;
            this.$finishShelf = function1;
            this.$notificationDisplayManager = dk8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$viewModel, this.this$0, this.$activity, this.$onExportSuccess, this.$finishShelf, this.$notificationDisplayManager, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z84 z84 = this.$viewModel;
                MutableStateFlow<z84.a> mutableStateFlow = z84.c;
                C0510a aVar = new C0510a(this.this$0, this.$activity, z84, this.$onExportSuccess, this.$finishShelf, this.$notificationDisplayManager);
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

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.qlc, ? super android.net.Uri, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v84(LifecycleOwner lifecycleOwner, z84 z84, x84 x84, Activity activity, Function2<? super qlc, ? super Uri, Unit> function2, Function1<? super Boolean, Unit> function1, dk8 dk8, Continuation<? super v84> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$viewModel = z84;
        this.this$0 = x84;
        this.$activity = activity;
        this.$onExportSuccess = function2;
        this.$finishShelf = function1;
        this.$notificationDisplayManager = dk8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v84(this.$lifecycleOwner, this.$viewModel, this.this$0, this.$activity, this.$onExportSuccess, this.$finishShelf, this.$notificationDisplayManager, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            a aVar = new a(this.$viewModel, this.this$0, this.$activity, this.$onExportSuccess, this.$finishShelf, this.$notificationDisplayManager, null);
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
        return ((v84) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
