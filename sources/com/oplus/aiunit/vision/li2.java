package com.oplus.aiunit.vision;

import java.util.HashSet;
import java.util.LinkedList;

/* compiled from: CJKSegmenter.java */
/* loaded from: classes8.dex */
public final class li2 implements kla {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList f6777a = new LinkedList();

    @Override // com.oplus.aiunit.vision.kla
    public final void a(bt0 bt0) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i = bt0.b[bt0.d];
        LinkedList linkedList = this.f6777a;
        boolean z7 = false;
        if (i != 0) {
            if (!linkedList.isEmpty()) {
                iz9[] iz9Arr = (iz9[]) linkedList.toArray(new iz9[linkedList.size()]);
                for (iz9 iz9 : iz9Arr) {
                    gi5 a2 = gi5.a();
                    char[] cArr = bt0.f2508a;
                    int i2 = bt0.d;
                    a2.getClass();
                    iz9 d = iz9.b.d(cArr, i2, 1, iz9);
                    int i3 = d.f5693a;
                    if ((i3 & 1) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        int i4 = bt0.c;
                        int i5 = d.c;
                        bt0.a(new kmb(i4, i5, (bt0.d - i5) + 1));
                        if ((d.f5693a & 2) > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z6) {
                            linkedList.remove(d);
                        }
                    } else {
                        if (i3 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            linkedList.remove(d);
                        }
                    }
                }
            }
            iz9 d2 = gi5.a().f4593a.d(bt0.f2508a, bt0.d, 1, null);
            int i6 = d2.f5693a;
            if ((i6 & 1) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                bt0.a(new kmb(bt0.c, bt0.d, 1));
                if ((d2.f5693a & 2) > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    linkedList.add(d2);
                }
            } else {
                if ((i6 & 2) > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    linkedList.add(d2);
                }
            }
        } else {
            linkedList.clear();
        }
        if (bt0.d == bt0.e - 1) {
            z7 = true;
        }
        if (z7) {
            linkedList.clear();
        }
        int size = linkedList.size();
        HashSet hashSet = bt0.f;
        if (size == 0) {
            hashSet.remove("CJK_SEGMENTER");
        } else {
            hashSet.add("CJK_SEGMENTER");
        }
    }

    @Override // com.oplus.aiunit.vision.kla
    public final void reset() {
        this.f6777a.clear();
    }
}
