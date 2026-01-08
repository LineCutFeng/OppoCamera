package com.oplus.gallery.addon.oshare;

import com.oplus.oshare.OplusOshareDevice;
import com.oplus.oshare.OplusOshareState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusOshareDeviceWrapper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/addon/oshare/OplusOshareDeviceWrapper;", "", "device", "Lcom/oplus/oshare/OplusOshareDevice;", "(Lcom/oplus/oshare/OplusOshareDevice;)V", "getDevice", "()Lcom/oplus/oshare/OplusOshareDevice;", "getHeadIconUrl", "", "getName", "getProgress", "", "getState", "Lcom/oplus/gallery/addon/oshare/OplusOshareStateWrapper;", "getVender", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OplusOshareDeviceWrapper {
    private final OplusOshareDevice device;

    public OplusOshareDeviceWrapper(OplusOshareDevice oplusOshareDevice) {
        Intrinsics.checkNotNullParameter(oplusOshareDevice, "device");
        this.device = oplusOshareDevice;
    }

    public final OplusOshareDevice getDevice() {
        return this.device;
    }

    public final String getHeadIconUrl() {
        return this.device.getHeadIconUrl();
    }

    public final String getName() {
        return this.device.getName();
    }

    public final int getProgress() {
        return this.device.getProgress();
    }

    public final OplusOshareStateWrapper getState() {
        OplusOshareState state = this.device.getState();
        Intrinsics.checkNotNullExpressionValue(state, "getState(...)");
        return new OplusOshareStateWrapper(state);
    }

    public final int getVender() {
        return this.device.getVender();
    }
}
