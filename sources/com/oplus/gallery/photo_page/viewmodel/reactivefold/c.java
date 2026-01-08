package com.oplus.gallery.photo_page.viewmodel.reactivefold;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowLayoutInfo;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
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

/* compiled from: PhotoReactiveFoldViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel$observeFoldingFeatureFlow$2", f = "PhotoReactiveFoldViewModel.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    int label;
    final /* synthetic */ PhotoReactiveFoldViewModel this$0;

    /* compiled from: PhotoReactiveFoldViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel$observeFoldingFeatureFlow$2$1", f = "PhotoReactiveFoldViewModel.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;
        final /* synthetic */ PhotoReactiveFoldViewModel this$0;

        /* compiled from: PhotoReactiveFoldViewModel.kt */
        @SourceDebugExtension({"SMAP\nPhotoReactiveFoldViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoReactiveFoldViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/reactivefold/PhotoReactiveFoldViewModel$observeFoldingFeatureFlow$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,300:1\n800#2,11:301\n*S KotlinDebug\n*F\n+ 1 PhotoReactiveFoldViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/reactivefold/PhotoReactiveFoldViewModel$observeFoldingFeatureFlow$2$1$1\n*L\n183#1:301,11\n*E\n"})
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.reactivefold.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0899a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PhotoReactiveFoldViewModel f14647a;

            public C0899a(PhotoReactiveFoldViewModel photoReactiveFoldViewModel) {
                this.f14647a = photoReactiveFoldViewModel;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean z;
                PhotoReactiveFoldViewModel.FoldStatus foldStatus;
                PhotoReactiveFoldViewModel.FoldStatus foldStatus2;
                ArrayList arrayList = new ArrayList();
                for (T t : ((WindowLayoutInfo) obj).getDisplayFeatures()) {
                    if (t instanceof FoldingFeature) {
                        arrayList.add(t);
                    }
                }
                FoldingFeature foldingFeature = (FoldingFeature) CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
                PhotoReactiveFoldViewModel photoReactiveFoldViewModel = this.f14647a;
                photoReactiveFoldViewModel.getClass();
                if (foldingFeature == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    foldStatus = PhotoReactiveFoldViewModel.FoldStatus.CLOSED;
                } else {
                    foldStatus = PhotoReactiveFoldViewModel.FoldStatus.OPENED;
                }
                kg8.i("PhotoReactiveFoldViewModel", new b(foldingFeature, foldStatus), 2);
                MutableLiveData<PhotoReactiveFoldViewModel.b> mutableLiveData = photoReactiveFoldViewModel.d;
                PhotoReactiveFoldViewModel.b value = mutableLiveData.getValue();
                if (value != null) {
                    foldStatus2 = value.b;
                } else {
                    foldStatus2 = null;
                }
                bd2.f(mutableLiveData, new PhotoReactiveFoldViewModel.b(foldStatus2, foldStatus));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity, PhotoReactiveFoldViewModel photoReactiveFoldViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.this$0 = photoReactiveFoldViewModel;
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
                C0899a aVar = new C0899a(this.this$0);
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
    public c(PhotoReactiveFoldViewModel photoReactiveFoldViewModel, Activity activity, Continuation<? super c> continuation) {
        super(2, continuation);
        this.this$0 = photoReactiveFoldViewModel;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PhotoReactiveFoldViewModel photoReactiveFoldViewModel = this.this$0;
            Lifecycle lifecycle = photoReactiveFoldViewModel.c.b;
            if (lifecycle != null) {
                Lifecycle.State state = Lifecycle.State.STARTED;
                a aVar = new a(this.$activity, photoReactiveFoldViewModel, null);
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
        return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
