package com.oplus.aiunit.vision;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataGateWayFactory.kt */
/* loaded from: classes9.dex */
public final class e45 implements hha {
    @Override // com.oplus.aiunit.vision.hha
    public List a(CopyOnWriteArrayList copyOnWriteArrayList) {
        boolean z;
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "inetAddresses");
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            InetAddress inetAddress = (InetAddress) obj;
            if (!(inetAddress instanceof Inet4Address) || ((Inet4Address) inetAddress).isLoopbackAddress()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
