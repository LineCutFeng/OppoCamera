package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudSyncOpenDevicesUiBean;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncOpenDevicesFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CloudSyncOpenDevicesFragment.kt */
/* loaded from: classes9.dex */
public final class ws3 extends Lambda implements Function2<View, CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean, Unit> {
    final /* synthetic */ CloudSyncOpenDevicesFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ws3(CloudSyncOpenDevicesFragment cloudSyncOpenDevicesFragment) {
        super(2);
        this.this$0 = cloudSyncOpenDevicesFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View view, CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean cloudSyncEmptyErrorUiBean) {
        invoke(view, cloudSyncEmptyErrorUiBean);
        return Unit.INSTANCE;
    }

    public final void invoke(View view, CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean cloudSyncEmptyErrorUiBean) {
        CloudSyncOpenDevicesFragment cloudSyncOpenDevicesFragment = this.this$0;
        int i = CloudSyncOpenDevicesFragment.l;
        cloudSyncOpenDevicesFragment.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(cloudSyncOpenDevicesFragment), null, null, new xs3(cloudSyncOpenDevicesFragment, null), 3, null);
    }
}
