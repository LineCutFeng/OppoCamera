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
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.SwitchStateManager$setAlbumSync$1", f = "SwitchStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class skl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ boolean $open;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public skl(boolean z, Function0<Unit> function0, Continuation<? super skl> continuation) {
        super(2, continuation);
        this.$open = z;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new skl(this.$open, this.$callback, continuation);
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
            if (!this.$open) {
                switchState = SwitchState.CLOSE;
            } else if (au3.d().a()) {
                switchState = SwitchState.OPEN_ALL;
            } else {
                switchState = SwitchState.OPEN_ONLY_WIFI;
            }
            qkl qkl = qkl.f9039a;
            CloudKitError syncSwitch = a2.setSyncSwitch(switchState, qkl.a(qkl));
            if (syncSwitch.isSuccess()) {
                qkl.g = this.$open ? 1 : 0;
                qkl.b(qkl, StatusType.ALBUM_SYNC, qkl.g);
                Function0<Unit> function0 = this.$callback;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            StringBuilder sb = new StringBuilder("setAlbumSync open:");
            sb.append(this.$open);
            sb.append(" result:");
            sb.append(syncSwitch);
            sb.append(" albumSyncStatus:");
            d3c.a(sb, qkl.g, "SwitchStateManager", null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((skl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
