package com.oplus.synergy.castkit;

import android.util.Log;
import com.oplus.aiunit.vision.rma;
import com.oplus.linker.api.DisplayDevice;
import com.oplus.linker.api.ICastEngineServiceInterface;
import com.oplus.linker.api.IConnectDeviceCallback;
import com.oplus.linker.api.IMirrorConnectCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CastEngineKitClientManager.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/oplus/synergy/castkit/CastEngineKitClientManager$startCast$1$1", "Lcom/oplus/linker/api/IConnectDeviceCallback$Stub;", "Lcom/oplus/linker/api/DisplayDevice;", "device", "", "isNfcBluetooth", "", "onConnected", "onDisconnected", "synergy_castkit_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes9.dex */
public final class CastEngineKitClientManager$startCast$1$1 extends IConnectDeviceCallback.Stub {
    final /* synthetic */ rma $callback;
    final /* synthetic */ CastEngineKitClientManager this$0;

    public CastEngineKitClientManager$startCast$1$1(CastEngineKitClientManager castEngineKitClientManager, rma rma) {
        this.this$0 = castEngineKitClientManager;
    }

    @Override // com.oplus.linker.api.IConnectDeviceCallback
    public void onConnected(DisplayDevice displayDevice, boolean z) {
        Intrinsics.checkNotNullParameter(displayDevice, "device");
        ICastEngineServiceInterface iCastEngineServiceInterface = this.this$0.j;
        Intrinsics.checkNotNull(iCastEngineServiceInterface);
        iCastEngineServiceInterface.startCast(displayDevice, new IMirrorConnectCallback.Stub(this.this$0, null) { // from class: com.oplus.synergy.castkit.CastEngineKitClientManager$startCast$1$1$onConnected$1
            final /* synthetic */ rma $callback;
            final /* synthetic */ CastEngineKitClientManager this$0;

            {
                this.this$0 = r1;
            }

            @Override // com.oplus.linker.api.IMirrorConnectCallback
            public void onMirrorStarted(DisplayDevice displayDevice2) {
                Log.d(this.this$0.f16062a, Intrinsics.stringPlus("onMirrorStarted success  device -> ", displayDevice2));
                throw null;
            }
        });
    }

    @Override // com.oplus.linker.api.IConnectDeviceCallback
    public void onDisconnected(DisplayDevice displayDevice, boolean z) {
        Intrinsics.checkNotNullParameter(displayDevice, "device");
        throw null;
    }
}
