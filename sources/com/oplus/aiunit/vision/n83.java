package com.oplus.aiunit.vision;

import android.content.Context;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* compiled from: CastTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.track.CastTrackHelper$trackOnceADay$1", f = "CastTrackHelper.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class n83 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public n83(Continuation<? super n83> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n83(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Context context = null;
        boolean z2 = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            if (System.currentTimeMillis() - r8j.e(context2, "pref_cast_file_name", "last_send_time_key", 0) <= TextUtil.ONE_DAY) {
                return Unit.INSTANCE;
            }
            this.label = 1;
            if (DelayKt.delay(5000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int b = rz.b("o_content_change_to_mirror_count_key");
        int b2 = rz.b("manual_exit_o_content_count_key");
        int b3 = rz.b("auto_exit_o_content_count_key");
        int b4 = rz.b("mirror_auto_change_to_o_content_count_key");
        int b5 = rz.b("manual_change_to_o_content_count_key");
        int b6 = rz.b("o_content_remote_control_playback_resume_count_key");
        int b7 = rz.b("o_content_remote_control_playback_pause_count_key");
        int b8 = rz.b("o_content_remote_control_fast_forward_count_key");
        int b9 = rz.b("o_content_remote_control_fast_rewind_count_key");
        int b10 = rz.b("o_content_remote_control_add_volume_count_key");
        int b11 = rz.b("o_content_remote_control_minus_volume_count_key");
        if (b + b2 + b3 + b4 + b5 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (b6 + b7 + b8 + b9 + b10 + b11 == 0) {
            z2 = false;
        }
        kg8.e("CastTrackHelper", x8b.a("trackOContentStatusAndStatistics hasUsedOContent=", z, " hasUsedRemoteControl=", z2), null);
        if (z || z2) {
            ynm.c(kom.b, "2006022002", "2006022", null, false, new m83(b, b2, b3, b4, b5, b6, b7, b8, b9, b10, b11), 12);
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new k83(null), 3, null);
        }
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        r8j.k(context, "pref_cast_file_name", "last_send_time_key", System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n83) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
