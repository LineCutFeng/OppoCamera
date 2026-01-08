package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.olive.OLiveEditViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OLiveEditViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.olive.OLiveEditViewModel$updateOriginalCoverItem$1", f = "OLiveEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class bpd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $limitHeight;
    final /* synthetic */ int $limitWidth;
    final /* synthetic */ long $originalCoverTimeMs;
    int label;
    final /* synthetic */ OLiveEditViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bpd(long j, OLiveEditViewModel oLiveEditViewModel, int i, int i2, Continuation<? super bpd> continuation) {
        super(2, continuation);
        this.$originalCoverTimeMs = j;
        this.this$0 = oLiveEditViewModel;
        this.$limitWidth = i;
        this.$limitHeight = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bpd(this.$originalCoverTimeMs, this.this$0, this.$limitWidth, this.$limitHeight, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            StringBuilder b = kj1.b(obj, "[updateOriginalCoverItem] start getCoverItem TimeMs: ");
            b.append(this.$originalCoverTimeMs);
            kg8.b("OLiveEditViewModel", 3, b.toString());
            this.this$0.getClass();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bpd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
