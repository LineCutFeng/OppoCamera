package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: PhotoFuncViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.PhotoFuncViewModel$checkQuickLoadingState$2", f = "PhotoFuncViewModel.kt", i = {}, l = {406}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class psf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ c this$0;

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkQuickLoadingState, Photo loading timeout";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public psf(c cVar, Continuation<? super psf> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new psf(this.this$0, continuation);
    }

    /* JADX INFO: finally extract failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bd2.g(this.this$0.o, Boxing.boxBoolean(true));
                this.label = 1;
                if (DelayKt.delay(SDKConfig.CWR_TIME, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kg8.s("PhotoFuncViewModel", 3, null, a.INSTANCE, 4);
            bd2.g(this.this$0.o, Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            bd2.g(this.this$0.o, Boxing.boxBoolean(false));
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((psf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
