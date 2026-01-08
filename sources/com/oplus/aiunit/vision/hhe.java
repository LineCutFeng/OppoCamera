package com.oplus.aiunit.vision;

import java.util.HashMap;

/* compiled from: OplusIfdData.java */
/* loaded from: classes9.dex */
public final class hhe {
    public static final int[] d = {0, 1, 2, 3, 4};

    /* renamed from: a  reason: collision with root package name */
    public final int f5077a;
    public final HashMap b = new HashMap();
    public int c = 0;

    public hhe(int i) {
        this.f5077a = i;
    }

    public final ehe[] a() {
        HashMap hashMap = this.b;
        return (ehe[]) hashMap.values().toArray(new ehe[hashMap.size()]);
    }

    public final ehe b(short s) {
        return (ehe) this.b.get(Short.valueOf(s));
    }

    public final void c(short s) {
        this.b.remove(Short.valueOf(s));
    }

    public final ehe d(ehe ehe) {
        ehe.e = this.f5077a;
        return (ehe) this.b.put(Short.valueOf(ehe.f3691a), ehe);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof hhe)) {
            hhe hhe = (hhe) obj;
            if (hhe.f5077a == this.f5077a) {
                int size = hhe.b.size();
                HashMap hashMap = this.b;
                if (size == hashMap.size()) {
                    ehe[] a2 = hhe.a();
                    for (ehe ehe : a2) {
                        if (!ahe.v1.contains(Short.valueOf(ehe.f3691a)) && !ehe.equals((ehe) hashMap.get(Short.valueOf(ehe.f3691a)))) {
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
