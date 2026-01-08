package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.common.ntp.TimeStamp;
import java.net.DatagramPacket;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NtpV3Impl.kt */
/* loaded from: classes11.dex */
public final class cnd implements dnd {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f2911a = new byte[48];
    public volatile DatagramPacket b;

    @Override // com.oplus.aiunit.vision.dnd
    public final TimeStamp a() {
        return d(40);
    }

    public final synchronized DatagramPacket b() {
        if (this.b == null) {
            byte[] bArr = this.f2911a;
            this.b = new DatagramPacket(bArr, bArr.length);
            DatagramPacket datagramPacket = this.b;
            if (datagramPacket == null) {
                Intrinsics.throwNpe();
            }
            datagramPacket.setPort(123);
        }
        return this.b;
    }

    public final int c(int i) {
        byte[] bArr = this.f2911a;
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public final TimeStamp d(int i) {
        byte[] bArr = this.f2911a;
        long j = (long) 255;
        return new TimeStamp((((long) bArr[i + 7]) & j) | ((((long) bArr[i]) & j) << 56) | ((((long) bArr[i + 1]) & j) << 48) | ((((long) bArr[i + 2]) & j) << 40) | ((((long) bArr[i + 3]) & j) << 32) | ((((long) bArr[i + 4]) & j) << 24) | ((((long) bArr[i + 5]) & j) << 16) | ((((long) bArr[i + 6]) & j) << 8));
    }

    public final void e() {
        byte[] bArr = this.f2911a;
        bArr[0] = (byte) (((bArr[0] & 248) | 3) & 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || (true ^ Intrinsics.areEqual(cnd.class, obj.getClass()))) {
            return false;
        }
        return Arrays.equals(this.f2911a, ((cnd) obj).f2911a);
    }

    public final void f(TimeStamp timeStamp) {
        long ntpValue = timeStamp.ntpValue();
        for (int i = 7; i >= 0; i--) {
            this.f2911a[i + 40] = (byte) ((int) (255 & ntpValue));
            ntpValue >>>= 8;
        }
    }

    public final void g() {
        byte[] bArr = this.f2911a;
        bArr[0] = (byte) ((bArr[0] & 199) | 24);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2911a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[version:");
        byte[] bArr = this.f2911a;
        sb.append(((bArr[0] & 255) >> 3) & 7);
        sb.append(", mode:");
        sb.append(((bArr[0] & 255) >> 0) & 7);
        sb.append(", poll:");
        sb.append((int) bArr[2]);
        sb.append(", precision:");
        sb.append((int) bArr[3]);
        sb.append(", delay:");
        sb.append(c(4));
        sb.append(", dispersion(ms):");
        sb.append(((double) c(8)) / 65.536d);
        sb.append(", id:");
        int i = ((bArr[0] & 255) >> 3) & 7;
        int i2 = bArr[1] & 255;
        if (i == 3 || i == 4) {
            if (i2 == 0 || i2 == 1) {
                StringBuilder sb2 = new StringBuilder();
                for (int i3 = 0; i3 <= 3; i3++) {
                    char c = (char) bArr[i3 + 12];
                    if (c == 0) {
                        break;
                    }
                    sb2.append(c);
                }
                str = sb2.toString();
                Intrinsics.checkExpressionValueIsNotNull(str, "id.toString()");
            } else if (i == 4) {
                str = Integer.toHexString(c(12));
                Intrinsics.checkExpressionValueIsNotNull(str, "Integer.toHexString(referenceId)");
            }
            sb.append(str);
            sb.append(", xmitTime:");
            sb.append(a().toDateString());
            sb.append(" ]");
            return sb.toString();
        }
        if (i2 >= 2) {
            str = String.valueOf(bArr[12] & 255) + "." + (bArr[13] & 255) + "." + (bArr[14] & 255) + "." + (bArr[15] & 255);
        } else {
            str = Integer.toHexString(c(12));
            Intrinsics.checkExpressionValueIsNotNull(str, "Integer.toHexString(referenceId)");
        }
        sb.append(str);
        sb.append(", xmitTime:");
        sb.append(a().toDateString());
        sb.append(" ]");
        return sb.toString();
    }
}
