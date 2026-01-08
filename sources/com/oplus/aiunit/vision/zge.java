package com.oplus.aiunit.vision;

import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: OplusExifData.java */
/* loaded from: classes9.dex */
public final class zge {
    public byte[] b;
    public final ByteOrder d;

    /* renamed from: a  reason: collision with root package name */
    public final hhe[] f12991a = new hhe[5];
    public final ArrayList<byte[]> c = new ArrayList<>();

    public zge(ByteOrder byteOrder) {
        this.d = byteOrder;
    }

    public final ehe a(ehe ehe) {
        if (ehe == null) {
            return null;
        }
        int i = ehe.e;
        if (!ehe.h(i)) {
            return null;
        }
        hhe[] hheArr = this.f12991a;
        hhe hhe = hheArr[i];
        if (hhe == null) {
            hhe = new hhe(i);
            hheArr[i] = hhe;
        }
        return hhe.d(ehe);
    }

    public final ArrayList b() {
        ehe[] a2;
        ArrayList arrayList = new ArrayList();
        hhe[] hheArr = this.f12991a;
        for (hhe hhe : hheArr) {
            if (!(hhe == null || (a2 = hhe.a()) == null)) {
                for (ehe ehe : a2) {
                    arrayList.add(ehe);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    public final hhe c(int i) {
        if (ehe.h(i)) {
            return this.f12991a[i];
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zge)) {
            zge zge = (zge) obj;
            if (zge.d == this.d) {
                ArrayList<byte[]> arrayList = zge.c;
                int size = arrayList.size();
                ArrayList<byte[]> arrayList2 = this.c;
                if (size == arrayList2.size() && Arrays.equals(zge.b, this.b)) {
                    for (int i = 0; i < arrayList2.size(); i++) {
                        if (!Arrays.equals(arrayList.get(i), arrayList2.get(i))) {
                            return false;
                        }
                    }
                    for (int i2 = 0; i2 < 5; i2++) {
                        hhe c = zge.c(i2);
                        hhe c2 = c(i2);
                        if (!(c == c2 || c == null || c.equals(c2))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
