package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.constant.TriggerFuncOnLongPress;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoTrackViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.track.PhotoTrackViewModel$trackTriggerFuncOnImageLongPressEvent$1", f = "PhotoTrackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class q2h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TriggerFuncOnLongPress $func;
    int label;
    final /* synthetic */ h2h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q2h(TriggerFuncOnLongPress triggerFuncOnLongPress, h2h h2h, Continuation<? super q2h> continuation) {
        super(2, continuation);
        this.$func = triggerFuncOnLongPress;
        this.this$0 = h2h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q2h(this.$func, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ExtraMap extraMap = new ExtraMap();
            extraMap.putString("func", this.$func.getFuncAction());
            this.this$0.getClass();
            ynm.c(kom.b, "2006007083", "2006007", new DcsSingleTrackTemplate(), false, new o2h(extraMap), 8);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((q2h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
