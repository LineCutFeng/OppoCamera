package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudPageHelper.kt */
/* loaded from: classes9.dex */
public final class no3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Activity $activity;

    /* compiled from: CloudPageHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$showHeyTapDownloadOriginDialog$listDialog$1$1$1$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kim.g(R$string.heytap_cloud_sync_turn_off_download_origin_toast);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public no3(Activity activity) {
        super(0);
        this.$activity = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(null), 2, null);
        e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).L0(false);
        js3.c(this.$activity.getApplicationContext()).getClass();
        js3.a();
        do3.f3355a.getClass();
        do3.o(true);
    }
}
