package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: PhotoBrightenViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.brighten.PhotoBrightenViewModel$requestForceUpdateBrightenRegion$1", f = "PhotoBrightenViewModel.kt", i = {}, l = {610}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class faf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $reason;
    final /* synthetic */ long $updateDuration;
    int label;
    final /* synthetic */ i9f this$0;

    /* compiled from: PhotoBrightenViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;
        final /* synthetic */ long $updateDuration;
        final /* synthetic */ i9f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, long j, i9f i9f) {
            super(0);
            this.$reason = str;
            this.$updateDuration = j;
            this.this$0 = i9f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestForceUpdateBrightenRegion] requested by:" + this.$reason + " for duration:" + this.$updateDuration + ", requestNumber:" + this.this$0.T;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public faf(i9f i9f, long j, String str, Continuation<? super faf> continuation) {
        super(2, continuation);
        this.this$0 = i9f;
        this.$updateDuration = j;
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new faf(this.this$0, this.$updateDuration, this.$reason, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.c("PhotoBrightenViewModel", 3, new a(this.$reason, this.$updateDuration, this.this$0));
            i9f i9f = this.this$0;
            int i2 = i9f.T + 1;
            i9f.T = i2;
            MutableLiveData<Boolean> mutableLiveData = i9f.h;
            if (i2 > 0) {
                bd2.g(mutableLiveData, Boolean.TRUE);
            } else {
                bd2.g(mutableLiveData, Boolean.FALSE);
            }
            long j = this.$updateDuration;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i9f i9f2 = this.this$0;
        int i3 = i9f2.T - 1;
        i9f2.T = i3;
        MutableLiveData<Boolean> mutableLiveData2 = i9f2.h;
        if (i3 > 0) {
            bd2.g(mutableLiveData2, Boolean.TRUE);
        } else {
            bd2.g(mutableLiveData2, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((faf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
