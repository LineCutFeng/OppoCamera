package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.constant.TriggerFuncOnLongPress;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OLiveFileFormat;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OLiveFileStatus;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OLivePlayType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveProductTracker.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.OliveProductTracker$trackOLiveManualPlayEvent$1", f = "OliveProductTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class h1e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OLiveFileFormat $fileFormat;
    final /* synthetic */ long $fileSize;
    final /* synthetic */ OLiveFileStatus $fileStatus;
    final /* synthetic */ OLivePlayType $playType;
    final /* synthetic */ boolean $triggerLiftShift;
    int label;
    final /* synthetic */ j1e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h1e(long j, OLiveFileFormat oLiveFileFormat, OLiveFileStatus oLiveFileStatus, OLivePlayType oLivePlayType, j1e j1e, boolean z, Continuation<? super h1e> continuation) {
        super(2, continuation);
        this.$fileSize = j;
        this.$fileFormat = oLiveFileFormat;
        this.$fileStatus = oLiveFileStatus;
        this.$playType = oLivePlayType;
        this.this$0 = j1e;
        this.$triggerLiftShift = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h1e(this.$fileSize, this.$fileFormat, this.$fileStatus, this.$playType, this.this$0, this.$triggerLiftShift, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ExtraMap extraMap = new ExtraMap();
            extraMap.putLong("file_size", this.$fileSize);
            extraMap.putString("file_format", this.$fileFormat.getFormat());
            extraMap.putInt("file_status", this.$fileStatus.getStatus());
            extraMap.putInt("play_type", this.$playType.getType());
            this.this$0.getClass();
            i1e i1e = new i1e(extraMap);
            DcsSingleTrackTemplate dcsSingleTrackTemplate = new DcsSingleTrackTemplate();
            ynm ynm = kom.b;
            ynm.c(ynm, "2006007075", "2006007", dcsSingleTrackTemplate, false, i1e, 8);
            if (this.$playType == OLivePlayType.LONG_PRESS_PHOTO && !this.$triggerLiftShift) {
                ExtraMap extraMap2 = new ExtraMap();
                extraMap2.putString("func", TriggerFuncOnLongPress.FUNC_PLAY_OLIVE.getFuncAction());
                this.this$0.getClass();
                ynm.c(ynm, "2006007083", "2006007", new DcsSingleTrackTemplate(), false, new i1e(extraMap2), 8);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h1e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
