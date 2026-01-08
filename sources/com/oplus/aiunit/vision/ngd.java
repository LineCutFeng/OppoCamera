package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.common.ntp.TimeStamp;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NTPUDPClient.kt */
/* loaded from: classes11.dex */
public final class ngd extends n65 {
    public final m9m b(InetAddress inetAddress) {
        boolean z = true;
        if (!this.c) {
            DatagramSocket datagramSocket = new DatagramSocket();
            this.b = datagramSocket;
            datagramSocket.setSoTimeout(this.f7451a);
            this.c = true;
        }
        cnd cnd = new cnd();
        cnd.e();
        cnd.g();
        DatagramPacket b = cnd.b();
        if (b != null) {
            b.setAddress(inetAddress);
        }
        if (b != null) {
            b.setPort(123);
        }
        cnd cnd2 = new cnd();
        DatagramPacket b2 = cnd2.b();
        TimeStamp.Companion.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        long j = 2085978496000L;
        if (currentTimeMillis >= 2085978496000L) {
            z = false;
        }
        if (z) {
            j = -2208988800000L;
        }
        long j2 = currentTimeMillis - j;
        long j3 = (long) 1000;
        long j4 = j2 / j3;
        long j5 = ((j2 % j3) * 4294967296L) / j3;
        if (z) {
            j4 |= 2147483648L;
        }
        cnd.f(new TimeStamp(j5 | (j4 << 32)));
        DatagramSocket datagramSocket2 = this.b;
        if (datagramSocket2 == null) {
            Intrinsics.throwNpe();
        }
        datagramSocket2.send(b);
        DatagramSocket datagramSocket3 = this.b;
        if (datagramSocket3 == null) {
            Intrinsics.throwNpe();
        }
        datagramSocket3.receive(b2);
        return new m9m(cnd2, System.currentTimeMillis());
    }
}
