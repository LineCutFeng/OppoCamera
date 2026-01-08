package com.oplus.aiunit.vision;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Comparator;

/* compiled from: IP4FirstStrategy.kt */
/* loaded from: classes6.dex */
public final class aha<T> implements Comparator<InetAddress> {

    /* renamed from: a  reason: collision with root package name */
    public static final aha f1930a = new aha();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public final int compare(InetAddress inetAddress, InetAddress inetAddress2) {
        boolean z;
        InetAddress inetAddress3 = inetAddress;
        InetAddress inetAddress4 = inetAddress2;
        boolean z2 = false;
        if (!(inetAddress3 instanceof Inet4Address) || ((Inet4Address) inetAddress3).isLoopbackAddress()) {
            z = false;
        } else {
            z = true;
        }
        if ((inetAddress4 instanceof Inet4Address) && !((Inet4Address) inetAddress4).isLoopbackAddress()) {
            z2 = true;
        }
        if (!z2 || z) {
            return -1;
        }
        return 1;
    }
}
