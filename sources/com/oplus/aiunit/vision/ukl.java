package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;
import com.oplus.gallery.framework.abilities.ocloudsync.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SwitchStateManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.SwitchStateManager$setAllowMobileDataSync$1", f = "SwitchStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ukl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $allow;
    final /* synthetic */ Function0<Unit> $callback;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ukl(boolean z, Function0<Unit> function0, Continuation<? super ukl> continuation) {
        super(2, continuation);
        this.$allow = z;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ukl(this.$allow, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SwitchState switchState;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (vid.d()) {
                a.a().setEnableCtaRequest(true);
            }
            CloudSyncManager a2 = a.a();
            if (this.$allow) {
                switchState = SwitchState.OPEN_ALL;
            } else {
                switchState = SwitchState.OPEN_ONLY_WIFI;
            }
            qkl qkl = qkl.f9039a;
            CloudKitError syncSwitch = a2.setSyncSwitch(switchState, qkl.a(qkl));
            if (syncSwitch.isSuccess()) {
                qkl.h = this.$allow ? 1 : 0;
                qkl.b(qkl, StatusType.MOBILE_DATA_SYNC, qkl.h);
                Function0<Unit> function0 = this.$callback;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            StringBuilder sb = new StringBuilder("setAllowMobileDataSync allow:");
            sb.append(this.$allow);
            sb.append(" result:");
            sb.append(syncSwitch);
            sb.append(" mobileDataSync:");
            d3c.a(sb, qkl.h, "SwitchStateManager", null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ukl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
