package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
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

/* compiled from: PhotoInputArgumentsViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$setTargetHDRImageArgumentIfNeed$1", f = "PhotoInputArgumentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class fwf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ wrf $hdrImageArgument;
    int label;
    final /* synthetic */ PhotoInputArgumentsViewModel this$0;

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<setTargetHDRImageArgumentIfNeed> success";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fwf(PhotoInputArgumentsViewModel photoInputArgumentsViewModel, wrf wrf, Continuation<? super fwf> continuation) {
        super(2, continuation);
        this.this$0 = photoInputArgumentsViewModel;
        this.$hdrImageArgument = wrf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fwf(this.this$0, this.$hdrImageArgument, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            i9f C = this.this$0.c.C();
            wrf wrf = this.$hdrImageArgument;
            C.getClass();
            qi8.b("setTargetHdrImageArgument", new haf(C, wrf));
            Unit unit = Unit.INSTANCE;
            kg8.x("PhotoInputArgumentsViewModel", 3, a.INSTANCE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fwf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
