package com.oplus.gallery.addon.oshare;

import com.oplus.oshare.IOplusOshareCallback;
import com.oplus.oshare.OplusOshareDevice;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OShareServiceManager.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/oplus/gallery/addon/oshare/OShareServiceManager$oShareCallback$1", "Lcom/oplus/oshare/IOplusOshareCallback$Stub;", "onDeviceChanged", "", "deviceList", "", "Lcom/oplus/oshare/OplusOshareDevice;", "onSendSwitchChanged", "isOn", "", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OShareServiceManager$oShareCallback$1 extends IOplusOshareCallback.Stub {
    final /* synthetic */ OShareServiceManager this$0;

    public OShareServiceManager$oShareCallback$1(OShareServiceManager oShareServiceManager) {
        this.this$0 = oShareServiceManager;
    }

    public void onDeviceChanged(List<OplusOshareDevice> list) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, OShareServiceManager.Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$oShareCallback$1$onDeviceChanged$1(list, this.this$0, null), 2, null);
    }

    public void onSendSwitchChanged(boolean z) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, OShareServiceManager.Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$oShareCallback$1$onSendSwitchChanged$1(z, this.this$0, null), 2, null);
    }
}
