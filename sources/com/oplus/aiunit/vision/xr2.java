package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowLayoutInfo;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: CShotViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.CShotViewModel$observeFoldingFeatureFlow$2", f = "CShotViewModel.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xr2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    int label;
    final /* synthetic */ CShotViewModel this$0;

    /* compiled from: CShotViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.CShotViewModel$observeFoldingFeatureFlow$2$1", f = "CShotViewModel.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;
        final /* synthetic */ CShotViewModel this$0;

        /* compiled from: CShotViewModel.kt */
        @SourceDebugExtension({"SMAP\nCShotViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/CShotViewModel$observeFoldingFeatureFlow$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,333:1\n800#2,11:334\n*S KotlinDebug\n*F\n+ 1 CShotViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/CShotViewModel$observeFoldingFeatureFlow$2$1$1\n*L\n246#1:334,11\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.xr2$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0566a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CShotViewModel f12234a;

            public C0566a(CShotViewModel cShotViewModel) {
                this.f12234a = cShotViewModel;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                BaseViewModel.FoldStatus foldStatus;
                BaseViewModel.FoldStatus foldStatus2;
                ArrayList arrayList = new ArrayList();
                for (T t : ((WindowLayoutInfo) obj).getDisplayFeatures()) {
                    if (t instanceof FoldingFeature) {
                        arrayList.add(t);
                    }
                }
                FoldingFeature foldingFeature = (FoldingFeature) CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
                int i = CShotViewModel.C;
                CShotViewModel cShotViewModel = this.f12234a;
                if (cShotViewModel.isFullyFold(foldingFeature)) {
                    foldStatus = BaseViewModel.FoldStatus.CLOSED;
                } else {
                    foldStatus = BaseViewModel.FoldStatus.OPENED;
                }
                kg8.c("CShotViewModel", 3, new wr2(foldingFeature, foldStatus));
                BaseViewModel.b value = cShotViewModel.getFoldStatusDiff().getValue();
                if (value != null) {
                    foldStatus2 = value.b;
                } else {
                    foldStatus2 = null;
                }
                bd2.f(cShotViewModel.getFoldStatusDiffLiveData(), new BaseViewModel.b(foldStatus2, foldStatus));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity, CShotViewModel cShotViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.this$0 = cShotViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$activity, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<WindowLayoutInfo> windowLayoutInfo = WindowInfoTracker.Companion.getOrCreate(this.$activity).windowLayoutInfo(this.$activity);
                C0566a aVar = new C0566a(this.this$0);
                this.label = 1;
                if (windowLayoutInfo.collect(aVar, this) == coroutine_suspended) {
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
    public xr2(CShotViewModel cShotViewModel, Activity activity, Continuation<? super xr2> continuation) {
        super(2, continuation);
        this.this$0 = cShotViewModel;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xr2(this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CShotViewModel cShotViewModel = this.this$0;
            Lifecycle lifecycle = cShotViewModel.v;
            if (lifecycle != null) {
                Lifecycle.State state = Lifecycle.State.STARTED;
                a aVar = new a(this.$activity, cShotViewModel, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xr2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
