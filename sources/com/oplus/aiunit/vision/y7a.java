package com.oplus.aiunit.vision;

import java.util.HashMap;

/* compiled from: IDStatus.java */
/* loaded from: classes10.dex */
public final class y7a {
    public static final HashMap c;
    public static final HashMap d;

    /* renamed from: a  reason: collision with root package name */
    public int f12442a;
    public int b;

    static {
        HashMap hashMap = new HashMap();
        c = hashMap;
        HashMap hashMap2 = new HashMap();
        d = hashMap2;
        hashMap.put(0, 0);
        hashMap.put(1005, 100);
        hashMap.put(1001, 101);
        hashMap.put(1002, 101);
        hashMap.put(1003, 101);
        hashMap.put(1004, 101);
        hashMap.put(1000, 103);
        hashMap.put(1006, 102);
        hashMap.put(1007, 101);
        hashMap.put(2000, 200);
        hashMap.put(2001, 200);
        hashMap.put(2002, 200);
        hashMap.put(2003, 200);
        hashMap.put(3000, 300);
        hashMap2.put(0, 0);
        hashMap2.put(1005, 1);
        hashMap2.put(1001, 1);
        hashMap2.put(1002, 1);
        hashMap2.put(1003, 1);
        hashMap2.put(1004, 1);
        hashMap2.put(1000, 1);
        hashMap2.put(1006, 1);
        hashMap2.put(1007, 1);
        hashMap2.put(2000, 2);
        hashMap2.put(2001, 2);
        hashMap2.put(2002, 2);
        hashMap2.put(2003, 2);
        hashMap2.put(3000, 3);
    }

    public y7a(int i, int i2) {
        this.f12442a = i;
        this.b = i2;
    }

    public static int a(int i) {
        return ((Integer) c.get(Integer.valueOf(i))).intValue();
    }

    public static int b(int i) {
        return ((Integer) d.get(Integer.valueOf(i))).intValue();
    }

    public static int c(int i, int i2) {
        if (b(i) == 2 || b(i) == 3) {
            return i;
        }
        if (a(i) == 101 && a(i2) == 101) {
            return 1007;
        }
        if (a(i) >= a(i2)) {
            return i;
        }
        return i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IDStatus{mStatus=");
        sb.append(this.f12442a);
        sb.append(", mTip=");
        return kj1.a(sb, this.b, '}');
    }
}
