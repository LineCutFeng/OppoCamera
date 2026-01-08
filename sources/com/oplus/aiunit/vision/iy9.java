package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeyOafCast.kt */
/* loaded from: classes9.dex */
public final class iy9 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $connected;
    final /* synthetic */ o73 $device;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iy9(boolean z, o73 o73) {
        super(0);
        this.$connected = z;
        this.$device = o73;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("DeviceConnectListener notifySynergyTVConnectState ");
        sb.append(this.$connected);
        sb.append(' ');
        o73 o73 = this.$device;
        String str = null;
        sb.append(o73 != null ? Boolean.valueOf(o73.f) : null);
        sb.append(' ');
        gm5 gm5 = gm5.f4648a;
        o73 o732 = this.$device;
        if (o732 != null) {
            str = o732.f7918a;
        }
        sb.append(gm5.a(str));
        return sb.toString();
    }
}
