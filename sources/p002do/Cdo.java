package p002do;

import android.os.Parcel;
import com.oplus.aiunit.vision.be8;

/* renamed from: do.do  reason: invalid class name and invalid package */
/* loaded from: classes4.dex */
public final class Cdo {

    /* renamed from: do.do$do  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static class Cdo extends RuntimeException {
        public Cdo(String str) {
            super(str);
        }
    }

    public static int a(Parcel parcel, int i) {
        int b = b(parcel, i);
        if (b == 4) {
            return parcel.readInt();
        }
        StringBuilder a2 = be8.a("Expected size 4 got ", b, " (0x");
        a2.append(Integer.toHexString(b));
        a2.append(")");
        throw new Cdo(a2.toString());
    }

    public static int b(Parcel parcel, int i) {
        if ((i & -65536) != -65536) {
            return (i >> 16) & 65535;
        }
        return parcel.readInt();
    }
}
