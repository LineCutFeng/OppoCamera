package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.text.SimpleDateFormat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: CloudSyncTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper$onGalleryStart$1", f = "CloudSyncTrackHelper.kt", i = {0}, l = {401}, m = "invokeSuspend", n = {"context"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class ju3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    public ju3(Continuation<? super ju3> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ju3(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        tt7[] u;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            if (System.currentTimeMillis() - r8j.e(context2, null, "cloud_pref_last_user_action_static_key", 0) <= 21600000) {
                return Unit.INSTANCE;
            }
            this.L$0 = context2;
            this.label = 1;
            if (DelayKt.delay(5000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            context = context2;
        } else if (i == 1) {
            context = (Context) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        e01.f().h(qu3.INSTANCE);
        long currentTimeMillis = System.currentTimeMillis();
        String str = CloudSyncTrackHelper.b + CloudSyncTrackHelper.e;
        String str2 = "bucket_id=" + a.e(str);
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        int i2 = CloudSyncTrackHelper.i(2, str2) + CloudSyncTrackHelper.i(1, str2);
        tt7 tt7 = new tt7(str);
        int i3 = 0;
        if (!tt7.e() || !tt7.p()) {
            z = false;
        }
        if (z && (u = tt7.u()) != null) {
            i3 = u.length;
        }
        StringBuilder a2 = bl2.a("checkCameraScan mediaCount : ", i2, "; fileCount : ", i3, ", cost time:");
        a2.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("CloudSyncTrackHelper", a2.toString(), null);
        r8j.k(context, null, "cloud_pref_last_user_action_static_key", System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ju3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
