package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CastTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.track.CastTrackHelper$asyncSetOContentTrackData$1", f = "CastTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class k83 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public k83(Continuation<? super k83> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k83(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            rz.a("o_content_change_to_mirror_count_key", 0);
            rz.a("manual_exit_o_content_count_key", 0);
            rz.a("auto_exit_o_content_count_key", 0);
            rz.a("mirror_auto_change_to_o_content_count_key", 0);
            rz.a("manual_change_to_o_content_count_key", 0);
            rz.a("o_content_remote_control_playback_resume_count_key", 0);
            rz.a("o_content_remote_control_playback_pause_count_key", 0);
            rz.a("o_content_remote_control_fast_forward_count_key", 0);
            rz.a("o_content_remote_control_fast_rewind_count_key", 0);
            rz.a("o_content_remote_control_add_volume_count_key", 0);
            rz.a("o_content_remote_control_minus_volume_count_key", 0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((k83) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
