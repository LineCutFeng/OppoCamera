package com.oplus.gallery.framework.abilities.cast.protocol.dlna.os12dlna.player;

import com.android.dlna.service.sdk.DeviceInfo;
import com.oplus.aiunit.vision.hn5;
import com.oplus.aiunit.vision.mh5;
import com.oplus.aiunit.vision.y11;

/* loaded from: classes9.dex */
public final class CompatDlnaPlayer extends hn5 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f14084a = 0;

    static {
        String str = (String) y11.a.A.getValue();
    }

    public static void c(CompatDlnaPlayer compatDlnaPlayer) {
        compatDlnaPlayer.getClass();
        throw null;
    }

    public static mh5 d(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return null;
        }
        mh5 mh5 = new mh5();
        deviceInfo.getDeviceIp();
        deviceInfo.getDevicePort();
        deviceInfo.getDeviceManufacturer();
        deviceInfo.getDeviceName();
        deviceInfo.getUid();
        deviceInfo.getSupportMirror();
        return mh5;
    }

    public final boolean e() {
        throw null;
    }

    public final void f() {
        throw null;
    }
}
