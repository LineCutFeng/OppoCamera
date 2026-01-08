package com.oplus.aiunit.vision;

import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SyncSwitchOpenDeviceInfo;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudOpenDevicesEmptyErrorPreference;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudSyncOpenDeviceItemPreference;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudSyncOpenDevicesUiBean;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.a;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncOpenDevicesFragment;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CloudSyncOpenDevicesFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncOpenDevicesFragment$requestDeviceList$1", f = "CloudSyncOpenDevicesFragment.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class xs3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CloudSyncOpenDevicesFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xs3(CloudSyncOpenDevicesFragment cloudSyncOpenDevicesFragment, Continuation<? super xs3> continuation) {
        super(2, continuation);
        this.this$0 = cloudSyncOpenDevicesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xs3(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CloudSyncOpenDevicesFragment cloudSyncOpenDevicesFragment = this.this$0;
            int i2 = CloudSyncOpenDevicesFragment.l;
            cloudSyncOpenDevicesFragment.O1(1);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getDefault(), new a(null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        CloudSyncOpenDevicesUiBean cloudSyncOpenDevicesUiBean = (CloudSyncOpenDevicesUiBean) obj;
        if (cloudSyncOpenDevicesUiBean instanceof CloudSyncOpenDevicesUiBean.a) {
            CloudSyncOpenDevicesFragment cloudSyncOpenDevicesFragment2 = this.this$0;
            CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean cloudSyncEmptyErrorUiBean = ((CloudSyncOpenDevicesUiBean.a) cloudSyncOpenDevicesUiBean).f14196a;
            int i3 = CloudSyncOpenDevicesFragment.l;
            cloudSyncOpenDevicesFragment2.O1(4);
            CloudOpenDevicesEmptyErrorPreference cloudOpenDevicesEmptyErrorPreference = cloudSyncOpenDevicesFragment2.i;
            if (cloudOpenDevicesEmptyErrorPreference != null) {
                cloudOpenDevicesEmptyErrorPreference.b = cloudSyncEmptyErrorUiBean;
                cloudOpenDevicesEmptyErrorPreference.notifyChanged();
            }
        } else if (cloudSyncOpenDevicesUiBean instanceof CloudSyncOpenDevicesUiBean.b) {
            CloudSyncOpenDevicesFragment cloudSyncOpenDevicesFragment3 = this.this$0;
            List<SyncSwitchOpenDeviceInfo> list = ((CloudSyncOpenDevicesUiBean.b) cloudSyncOpenDevicesUiBean).f14197a;
            int i4 = CloudSyncOpenDevicesFragment.l;
            cloudSyncOpenDevicesFragment3.O1(2);
            if (list != null) {
                for (SyncSwitchOpenDeviceInfo syncSwitchOpenDeviceInfo : list) {
                    CloudSyncOpenDeviceItemPreference cloudSyncOpenDeviceItemPreference = new CloudSyncOpenDeviceItemPreference(cloudSyncOpenDevicesFragment3.getContext());
                    Intrinsics.checkNotNullParameter(syncSwitchOpenDeviceInfo, "data");
                    cloudSyncOpenDeviceItemPreference.f14194a = syncSwitchOpenDeviceInfo;
                    cloudSyncOpenDeviceItemPreference.notifyChanged();
                    COUIPreferenceCategory cOUIPreferenceCategory = cloudSyncOpenDevicesFragment3.j;
                    if (cOUIPreferenceCategory != null) {
                        cOUIPreferenceCategory.addPreference(cloudSyncOpenDeviceItemPreference);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xs3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
