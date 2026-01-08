package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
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

/* compiled from: PhotoContentLoadingViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.contentloading.PhotoContentLoadingViewModel$subscribeLiveDataFromViewModel$1", f = "PhotoContentLoadingViewModel.kt", i = {}, l = {550}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class jkf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ tjf this$0;

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ tjf f5933a;

        public a(tjf tjf) {
            this.f5933a = tjf;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            PhotoItemViewData photoItemViewData;
            jj5 jj5 = (jj5) obj;
            qi8.d("PhotoContentLoadingViewModel.focusSlotViewDataDiff");
            tjf tjf = this.f5933a;
            jj5 value = tjf.c.H().f.getValue();
            if (!(value == null || (photoItemViewData = value.b) == null || !value.a())) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(tjf, Dispatchers.getIO(), null, new fkf(tjf, photoItemViewData, null), 2, null);
            }
            tjf.h(tjf, value);
            qi8.g();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jkf(tjf tjf, Continuation<? super jkf> continuation) {
        super(2, continuation);
        this.this$0 = tjf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jkf(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<jj5> mutableStateFlow = this.this$0.c.H().f;
            a aVar = new a(this.this$0);
            this.label = 1;
            if (u38.b(mutableStateFlow, aVar, this) == coroutine_suspended) {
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
        return ((jkf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
