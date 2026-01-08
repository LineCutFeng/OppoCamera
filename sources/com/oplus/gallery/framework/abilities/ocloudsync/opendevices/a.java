package com.oplus.gallery.framework.abilities.ocloudsync.opendevices;

import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.oplus.aiunit.vision.ys3;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudSyncOpenDevicesUiBean;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CloudSyncOpenDevicesRepository.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudSyncOpenDevicesRepository$getDeviceList$2", f = "CloudSyncOpenDevicesRepository.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CloudSyncOpenDevicesUiBean>, Object> {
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
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!NetworkMonitor.c()) {
                return new CloudSyncOpenDevicesUiBean.a(CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean.NOT_NETWORK);
            }
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            CloudSyncManager.getInstance().getSyncSwitchOpenDeviceList(new ys3(cancellableContinuationImpl));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        if (list == null) {
            return new CloudSyncOpenDevicesUiBean.a(CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean.ERROR);
        }
        if (list.isEmpty()) {
            return new CloudSyncOpenDevicesUiBean.a(CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean.EMPTY);
        }
        return new CloudSyncOpenDevicesUiBean.b(list);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CloudSyncOpenDevicesUiBean> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
