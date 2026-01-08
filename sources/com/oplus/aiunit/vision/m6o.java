package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import java.util.GregorianCalendar;
import kotlin.io.encoding.Base64;
import okhttp3.HttpUrl;

/* compiled from: XMPMetaImpl.java */
/* loaded from: classes.dex */
public final class m6o implements i6o {

    /* renamed from: a  reason: collision with root package name */
    public final o6o f7066a;

    public m6o() {
        this.f7066a = new o6o(null, null, null);
    }

    public static void e(o6o o6o, Object obj, n7i n7i) {
        String str;
        byte[] bArr;
        n7i l = o6o.l();
        int i = l.f11278a | n7i.f11278a;
        l.b(i);
        l.f11278a = i;
        String str2 = null;
        if ((o6o.l().f11278a & 7936) == 0) {
            if (obj == null) {
                str = null;
            } else if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    str = "True";
                } else {
                    str = "False";
                }
            } else if (obj instanceof Integer) {
                str = String.valueOf(((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                str = String.valueOf(((Long) obj).longValue());
            } else if (obj instanceof Double) {
                str = String.valueOf(((Double) obj).doubleValue());
            } else if (obj instanceof f6o) {
                str = fo7.l((f6o) obj);
            } else if (obj instanceof GregorianCalendar) {
                int i2 = g6o.f4442a;
                str = fo7.l(new h6o((GregorianCalendar) obj));
            } else if (obj instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj;
                byte[] bArr3 = lk1.f6807a;
                byte[] bArr4 = new byte[((bArr2.length + 2) / 3) * 4];
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int i5 = i3 + 3;
                    int length = bArr2.length;
                    bArr = lk1.f6807a;
                    if (i5 > length) {
                        break;
                    }
                    int i6 = i3 + 1;
                    int i7 = i6 + 1;
                    int i8 = ((bArr2[i3] & 255) << 16) | ((bArr2[i6] & 255) << 8);
                    int i9 = i7 + 1;
                    int i10 = i8 | ((bArr2[i7] & 255) << 0);
                    int i11 = i4 + 1;
                    bArr4[i4] = bArr[(i10 & 16515072) >> 18];
                    int i12 = i11 + 1;
                    bArr4[i11] = bArr[(i10 & 258048) >> 12];
                    int i13 = i12 + 1;
                    bArr4[i12] = bArr[(i10 & 4032) >> 6];
                    i4 = i13 + 1;
                    bArr4[i13] = bArr[i10 & 63];
                    i3 = i9;
                }
                if (bArr2.length - i3 == 2) {
                    int i14 = ((bArr2[i3 + 1] & 255) << 8) | ((bArr2[i3] & 255) << 16);
                    int i15 = i4 + 1;
                    bArr4[i4] = bArr[(i14 & 16515072) >> 18];
                    int i16 = i15 + 1;
                    bArr4[i15] = bArr[(i14 & 258048) >> 12];
                    bArr4[i16] = bArr[(i14 & 4032) >> 6];
                    bArr4[i16 + 1] = Base64.padSymbol;
                } else if (bArr2.length - i3 == 1) {
                    int i17 = (bArr2[i3] & 255) << 16;
                    int i18 = i4 + 1;
                    bArr4[i4] = bArr[(i17 & 16515072) >> 18];
                    int i19 = i18 + 1;
                    bArr4[i18] = bArr[(i17 & 258048) >> 12];
                    bArr4[i19] = Base64.padSymbol;
                    bArr4[i19 + 1] = Base64.padSymbol;
                }
                str = new String(bArr4);
            } else {
                str = obj.toString();
            }
            if (str != null) {
                boolean[] zArr = p9n.f8401a;
                StringBuffer stringBuffer = new StringBuffer(str);
                for (int i20 = 0; i20 < stringBuffer.length(); i20++) {
                    if (p9n.a(stringBuffer.charAt(i20))) {
                        stringBuffer.setCharAt(i20, ' ');
                    }
                }
                str2 = stringBuffer.toString();
            }
            if (!o6o.l().c(32) || !"xml:lang".equals(o6o.f7913a)) {
                o6o.b = str2;
            } else {
                o6o.b = p9n.e(str2);
            }
        } else if (obj != null && obj.toString().length() > 0) {
            throw new XMPException("Composite nodes can't have values", 102);
        } else if ((o6o.l().f11278a & 7936) == 0 || (n7i.f11278a & 7936) == (o6o.l().f11278a & 7936)) {
            o6o.d = null;
        } else {
            throw new XMPException("Requested and existing composite form mismatch", 102);
        }
    }

    @Override // com.oplus.aiunit.vision.i6o
    public final boolean F2(String str, String str2) {
        try {
            bse.c(str);
            bse.b(str2);
            if (su2.e(this.f7066a, s6o.g(str, str2), false, null) != null) {
                return true;
            }
            return false;
        } catch (XMPException unused) {
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.i6o
    public final l6o G5(String str, String str2) {
        bse.c(str);
        bse.b(str2);
        o6o e = su2.e(this.f7066a, s6o.g(str, str2), false, null);
        if (e == null) {
            return null;
        }
        String str3 = e.b;
        if (str3 == null && !e.l().i()) {
            str3 = "";
        }
        return new l6o(str3);
    }

    @Override // com.oplus.aiunit.vision.i6o
    public final void L4(String str, String str2, Object obj, n7i n7i) {
        bse.c(str);
        bse.b(str2);
        n7i j = su2.j(n7i, obj);
        o6o e = su2.e(this.f7066a, s6o.g(str, str2), true, j);
        if (e != null) {
            e(e, obj, j);
            return;
        }
        throw new XMPException("Specified property does not exist", 102);
    }

    @Override // com.oplus.aiunit.vision.i6o
    public final void Y0(n7i n7i) {
        boolean z;
        bse.c("http://ns.google.com/photos/1.0/container/");
        bse.a("Container:Directory");
        n7i n7i2 = new n7i();
        if ((n7i2.f11278a & -7681) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            n7i j = su2.j(n7i2, null);
            q6o g = s6o.g("http://ns.google.com/photos/1.0/container/", "Container:Directory");
            o6o o6o = this.f7066a;
            o6o e = su2.e(o6o, g, false, null);
            if (e != null) {
                if (!e.l().g()) {
                    throw new XMPException("The named property is not an array", 102);
                }
            } else if (j.g()) {
                e = su2.e(o6o, g, true, j);
                if (e == null) {
                    throw new XMPException("Failure creating array node", 102);
                }
            } else {
                throw new XMPException("Explicit arrayOptions required to create new array", 103);
            }
            o6o o6o2 = new o6o(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, null, null);
            n7i j2 = su2.j(n7i, null);
            int j3 = e.j() + 1;
            if (1 <= j3) {
                e.a(j3, o6o2);
                e(o6o2, null, j2);
                return;
            }
            throw new XMPException("Array index out of bounds", 104);
        }
        throw new XMPException("Only array form flags allowed for arrayOptions", 103);
    }

    @Override // com.oplus.aiunit.vision.i6o
    public final void Z4(Object obj, String str, String str2) {
        L4(str, str2, obj, null);
    }

    public final int a() {
        bse.c("http://ns.google.com/photos/1.0/container/");
        bse.a("Container:Directory");
        o6o e = su2.e(this.f7066a, s6o.g("http://ns.google.com/photos/1.0/container/", "Container:Directory"), false, null);
        if (e == null) {
            return 0;
        }
        if (e.l().g()) {
            return e.j();
        }
        throw new XMPException("The named property is not an array", 102);
    }

    public final l6o b(String str, String str2) {
        bse.c("http://ns.google.com/photos/1.0/container/");
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty array name", 4);
        }
        StringBuilder a2 = wdo.a(str);
        a2.append(w07.g(str2));
        return G5("http://ns.google.com/photos/1.0/container/", a2.toString());
    }

    @Override // com.oplus.aiunit.vision.i6o
    public final void c(String str, String str2) {
        try {
            bse.c(str);
            bse.b(str2);
            o6o e = su2.e(this.f7066a, s6o.g(str, str2), false, null);
            if (e != null) {
                su2.c(e);
            }
        } catch (XMPException unused) {
        }
    }

    @Override // java.lang.Object
    public final Object clone() {
        return new m6o(this.f7066a.f());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009c, code lost:
        throw new com.adobe.internal.xmp.XMPException("Language qualifier must be first", 102);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0152, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01a0, code lost:
        if (r9 != false) goto L_0x0220;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01c0, code lost:
        if (r9 != false) goto L_0x0220;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(java.lang.String r19) {
        /*
        // Method dump skipped, instructions count: 573
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m6o.d(java.lang.String):void");
    }

    @Override // com.oplus.aiunit.vision.i6o
    public final void n6(String str, String str2, String str3) {
        bse.c("http://ns.google.com/photos/1.0/container/");
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty array name", 4);
        }
        StringBuilder a2 = wdo.a(str);
        a2.append(w07.g(str2));
        L4("http://ns.google.com/photos/1.0/container/", a2.toString(), str3, null);
    }

    public m6o(o6o o6o) {
        this.f7066a = o6o;
    }
}
