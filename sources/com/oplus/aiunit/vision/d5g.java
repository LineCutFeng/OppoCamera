package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuControlViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$notifyHideWatermarkCorner$1", f = "PhotoMenuControlViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class d5g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cornerId;
    int label;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d5g(String str, PhotoMenuControlViewModel photoMenuControlViewModel, Continuation<? super d5g> continuation) {
        super(2, continuation);
        this.$cornerId = str;
        this.this$0 = photoMenuControlViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d5g(this.$cornerId, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = this.$cornerId;
            Intrinsics.checkNotNullParameter(str2, "currentCornerId");
            tzi a2 = rzi.a();
            if (a2 != null) {
                str = a2.f10594a;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                bd2.f(this.this$0.z, Boxing.boxBoolean(true));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d5g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
