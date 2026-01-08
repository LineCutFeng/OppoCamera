package com.oplus.aiunit.vision;

import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiKeywordsPriorityCompositeStrategy.kt */
@SourceDebugExtension({"SMAP\nMultiKeywordsPriorityCompositeStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiKeywordsPriorityCompositeStrategy.kt\ncom/oplus/andes/photos/kit/search/strategy/MultiKeywordsPriorityCompositeStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1855#2:47\n766#2:48\n857#2,2:49\n1855#2,2:51\n1856#2:53\n*S KotlinDebug\n*F\n+ 1 MultiKeywordsPriorityCompositeStrategy.kt\ncom/oplus/andes/photos/kit/search/strategy/MultiKeywordsPriorityCompositeStrategy\n*L\n24#1:47\n26#1:48\n26#1:49,2\n27#1:51,2\n24#1:53\n*E\n"})
/* loaded from: classes7.dex */
public final class lbd implements lo4 {
    public static rh2 b(rh2 rh2) {
        if (!"UTF-8".equals(rh2.b())) {
            return rh2;
        }
        byte[] bArr = new byte[8];
        rh2 rh22 = new rh2((rh2.b * 4) / 3);
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = rh2.b;
            if (i >= i4) {
                if (z) {
                    for (int i5 = 0; i5 < i2; i5++) {
                        byte[] c = c(bArr[i5]);
                        int length = c.length;
                        rh22.a(rh22.b + length);
                        System.arraycopy(c, 0, rh22.f9480a, rh22.b, length);
                        rh22.b += length;
                    }
                }
                return rh22;
            } else if (i < i4) {
                int i6 = rh2.f9480a[i] & 255;
                if (z) {
                    if (i3 <= 0 || (i6 & 192) != 128) {
                        byte[] c2 = c(bArr[0]);
                        int length2 = c2.length;
                        rh22.a(rh22.b + length2);
                        System.arraycopy(c2, 0, rh22.f9480a, rh22.b, length2);
                        rh22.b += length2;
                        i -= i2;
                    } else {
                        int i7 = i2 + 1;
                        bArr[i2] = (byte) i6;
                        i3--;
                        if (i3 == 0) {
                            rh22.a(rh22.b + i7);
                            System.arraycopy(bArr, 0, rh22.f9480a, rh22.b, i7);
                            rh22.b += i7;
                        } else {
                            i2 = i7;
                        }
                    }
                    z = false;
                    i2 = 0;
                } else if (i6 < 127) {
                    rh22.a(rh22.b + 1);
                    byte[] bArr2 = rh22.f9480a;
                    int i8 = rh22.b;
                    rh22.b = i8 + 1;
                    bArr2[i8] = (byte) i6;
                } else if (i6 >= 192) {
                    i3 = -1;
                    int i9 = i6;
                    while (i3 < 8 && (i9 & 128) == 128) {
                        i3++;
                        i9 <<= 1;
                    }
                    bArr[i2] = (byte) i6;
                    i2++;
                    z = true;
                } else {
                    byte[] c3 = c((byte) i6);
                    int length3 = c3.length;
                    rh22.a(rh22.b + length3);
                    System.arraycopy(c3, 0, rh22.f9480a, rh22.b, length3);
                    rh22.b += length3;
                }
                i++;
            } else {
                throw new IndexOutOfBoundsException("The index exceeds the valid buffer area");
            }
        }
    }

    public static byte[] c(byte b) {
        int i = b & 255;
        if (i >= 128) {
            try {
                return (i == 129 || i == 141 || i == 143 || i == 144 || i == 157) ? new byte[]{32} : new String(new byte[]{b}, "cp1252").getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return new byte[]{b};
    }

    public static double d(double d) {
        if (d == 0.0d) {
            return 0.0d;
        }
        return z51.a(d, 8.0d, 3.0d, 25.0d);
    }

    public static int e() {
        try {
            Class<?> cls = Class.forName(s2n.f9740a);
            return ((Integer) cls.getDeclaredMethod(s2n.b, new Class[0]).invoke(cls, new Object[0])).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String f() {
        String str = s2n.f9740a;
        String a2 = epl.a(e7j.h("zg&j}adl&~mz{agf&gxd}{zge"), "");
        if ("".equals(a2)) {
            return epl.a(e7j.h("zg&j}adl&~mz{agf&gxxgzge"), "");
        }
        return a2;
    }

    public static double g(double d) {
        if (d == 0.0d) {
            return 0.0d;
        }
        return z51.a(d, 30.0d, 3.62d, 194.0d);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007b, code lost:
        if ((!r7.isEmpty()) != false) goto L_0x007d;
     */
    @Override // com.oplus.aiunit.vision.lo4
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.andes.photos.kit.search.data.a a(java.lang.String r6, com.oplus.aiunit.vision.gbi r7) {
        /*
            r5 = this;
            java.lang.String r5 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r5)
            com.oplus.andes.photos.kit.search.data.a r5 = new com.oplus.andes.photos.kit.search.data.a
            r5.<init>()
            com.oplus.andes.photos.kit.search.data.b r0 = new com.oplus.andes.photos.kit.search.data.b
            r0.<init>(r6)
            java.util.ArrayList r7 = r7.f4511a
            java.util.Iterator r7 = r7.iterator()
        L_0x0015:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x005d
            java.lang.Object r1 = r7.next()
            com.oplus.aiunit.vision.add r1 = (com.oplus.aiunit.vision.add) r1
            java.util.ArrayList r1 = r1.f1877a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x002c:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0049
            java.lang.Object r3 = r1.next()
            r4 = r3
            com.oplus.aiunit.vision.ev1 r4 = (com.oplus.aiunit.vision.ev1) r4
            java.util.List<T> r4 = r4.d
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto L_0x002c
            r2.add(r3)
            goto L_0x002c
        L_0x0049:
            java.util.Iterator r1 = r2.iterator()
        L_0x004d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0015
            java.lang.Object r2 = r1.next()
            com.oplus.aiunit.vision.ev1 r2 = (com.oplus.aiunit.vision.ev1) r2
            r0.f(r2)
            goto L_0x004d
        L_0x005d:
            java.util.ArrayList r7 = r0.l
            java.lang.String r1 = "mIndexSearchResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)
            boolean r7 = r7.isEmpty()
            r7 = r7 ^ 1
            java.lang.String r1 = "MultiKeywordsPriorityCompositeStrategy"
            if (r7 != 0) goto L_0x007d
            java.util.ArrayList r7 = r0.c
            java.lang.String r2 = "mLabelResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)
            boolean r7 = r7.isEmpty()
            r7 = r7 ^ 1
            if (r7 == 0) goto L_0x0089
        L_0x007d:
            java.lang.String r7 = "[composite] query: "
            java.lang.String r2 = ", mIndexSearchResult or mLabelResult isn't empty, clear mMultiModalSearchResult."
            com.oplus.aiunit.vision.s13.c(r7, r6, r2, r1)
            java.util.ArrayList r6 = r0.k
            r6.clear()
        L_0x0089:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "[composite] andesSingleQueryResult:"
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.yzb.a(r1, r6)
            r5.b(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lbd.a(java.lang.String, com.oplus.aiunit.vision.gbi):com.oplus.andes.photos.kit.search.data.a");
    }
}
