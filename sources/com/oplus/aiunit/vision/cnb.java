package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LiftShiftProductTracker.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker$trackEnterLnSResultViewEvent$2", f = "LiftShiftProductTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class cnb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ String $lnsResult;
    final /* synthetic */ long $longPressTime;
    final /* synthetic */ ExtraMap $trackMap;
    int label;
    final /* synthetic */ LiftShiftProductTracker this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cnb(LiftShiftProductTracker liftShiftProductTracker, String str, ExtraMap extraMap, String str2, long j, Continuation<? super cnb> continuation) {
        super(2, continuation);
        this.this$0 = liftShiftProductTracker;
        this.$filePath = str;
        this.$trackMap = extraMap;
        this.$lnsResult = str2;
        this.$longPressTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cnb(this.this$0, this.$filePath, this.$trackMap, this.$lnsResult, this.$longPressTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LiftShiftProductTracker liftShiftProductTracker = this.this$0;
            this.$trackMap.put("lift_shift_tags", LiftShiftProductTracker.a(liftShiftProductTracker, this.$filePath, liftShiftProductTracker.f14651a.getContext()));
            this.$trackMap.put("lift_shift_result", this.$lnsResult);
            this.$trackMap.put("long_click_time", Boxing.boxLong(this.$longPressTime));
            LiftShiftProductTracker.b(this.this$0, "2006007071", this.$trackMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cnb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
