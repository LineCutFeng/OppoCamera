package com.oplus.aiunit.vision;

import kotlin.text.Charsets;

/* compiled from: AreaEnv.java */
/* loaded from: classes7.dex */
public final class c61 {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f2655a = {121, 101, 101, 97, 98, 43, 62, 62};
    public static final int[] b = {63, 114, 126, 124};
    public static final int[] c = {63, 114, 127};
    public static final String[] d = {"lito", "holi", "bengal"};
    public static String e;

    public static final String a(int[]... iArr) {
        int length = iArr.length;
        int i = 0;
        for (int[] iArr2 : iArr) {
            i += iArr2.length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int[] iArr3 = iArr[i3];
            int length2 = iArr3.length;
            byte[] bArr2 = new byte[length2];
            for (int i4 = 0; i4 < length2; i4++) {
                bArr2[i4] = (byte) (iArr3[i4] ^ 17);
            }
            System.arraycopy(bArr2, 0, bArr, i2, iArr[i3].length);
            i2 += iArr[i3].length;
        }
        return new String(bArr, Charsets.UTF_8);
    }
}
