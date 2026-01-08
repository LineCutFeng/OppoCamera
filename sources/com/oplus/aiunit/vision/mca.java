package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pdi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: IKArbitrator.java */
/* loaded from: classes8.dex */
public final class mca {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7116a = new ArrayList();
    public pdi b;

    /* compiled from: IKArbitrator.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f7117a;
        public final int b;
        public final String c;

        public a(int i, int i2, String str) {
            this.f7117a = i;
            this.b = i2;
            this.c = str;
        }
    }

    public final ArrayList a(bt0 bt0) {
        boolean z;
        pdi pdi = bt0.g;
        this.b = pdi;
        int i = pdi.c;
        int i2 = 0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || i > 4) {
            kg8.K("IKSegmenter", "IKArbitrator stop process size is " + this.b.c, null);
            return null;
        }
        pdi.a aVar = pdi.f8447a;
        pdi.a aVar2 = pdi.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        pdi.a aVar3 = null;
        int i3 = 0;
        for (pdi.a aVar4 = aVar; aVar4 != null; aVar4 = aVar4.b) {
            if (aVar4.a() == 0) {
                arrayList.add(aVar4);
            } else if (aVar3 == null) {
                aVar3 = aVar4;
            }
            if (aVar4.a() > i3) {
                bt0.j = true;
            }
            arrayList2.add(aVar4.d());
            i3 = Math.max(i3, aVar4.b());
        }
        String str = bt0.i;
        if (!(aVar.a() == 0 && aVar2.b() == str.length())) {
            bt0.j = true;
        }
        boolean z2 = bt0.j;
        ArrayList arrayList3 = this.f7116a;
        if (!z2) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                pdi.a aVar5 = (pdi.a) it.next();
                if (aVar5 == aVar && aVar5.b() == str.length()) {
                    arrayList3.add(Arrays.asList(aVar5.d()));
                } else if (aVar2.a() != aVar.a()) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(aVar5.d());
                    b(new a(aVar5.a(), aVar5.b(), aVar5.d()), aVar3, -1, null, arrayList4);
                    arrayList2 = arrayList4;
                }
            }
            if (arrayList3.size() > 0) {
                for (String str2 : (List) arrayList3.get(0)) {
                    i2 += str2.length();
                }
                if (i2 != str.length()) {
                    bt0.j = true;
                }
            } else if (!arrayList2.isEmpty()) {
                bt0.j = true;
                arrayList3.add(arrayList2);
            }
            return arrayList3;
        } else if (arrayList2.isEmpty()) {
            return null;
        } else {
            arrayList3.add(arrayList2);
            return arrayList3;
        }
    }

    public final void b(a aVar, pdi.a aVar2, int i, pdi.a aVar3, ArrayList arrayList) {
        if (aVar3 != null && aVar3.b() == this.b.b.b()) {
            this.f7116a.add(arrayList);
        } else if (aVar2 != null) {
            if (i == -1 || aVar2.a() == i) {
                int a2 = aVar2.a();
                int a3 = aVar2.a();
                int i2 = aVar.b;
                if (i2 > a3) {
                    b(aVar, aVar2.b, -1, null, arrayList);
                } else if (i2 == aVar2.a()) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(arrayList);
                    b(aVar, aVar2.b, a2, null, arrayList2);
                    arrayList.add(aVar2.d());
                    int b = aVar2.b();
                    b(new a(aVar.f7117a, b, aVar.c + aVar2.d()), aVar2.b, -1, aVar2, arrayList);
                }
            }
        }
    }
}
