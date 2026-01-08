package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;

/* compiled from: ConfigInfoFlow.kt */
/* loaded from: classes9.dex */
public final class lq4 implements sna {
    @Override // com.oplus.aiunit.vision.sna
    public final lnl a(int i) {
        if (!NetworkMonitor.d) {
            return new lnl(false, 109);
        }
        au3.d().getClass();
        if ((!vid.d()) || (!au3.i())) {
            return new lnl(false, 102);
        }
        return new lnl(true, 0);
    }
}
