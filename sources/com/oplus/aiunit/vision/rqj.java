package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.ibi;
import com.oplus.aiunit.vision.upl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: SegmentData.java */
/* loaded from: classes7.dex */
public final class rqj {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f9581a;
    public ArrayList b;
    public ArrayList c;
    public ArrayList d;
    public List<chd> e;
    public ibi f;
    public upl g;
    public String h;
    public String i;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public int u = 0;

    /* JADX WARNING: Removed duplicated region for block: B:5:0x000a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d(java.util.List r2) {
        /*
            java.util.Iterator r2 = r2.iterator()
        L_0x0004:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x001e
            java.lang.Object r0 = r2.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1 = 8192(0x2000, float:1.148E-41)
            if (r0 == r1) goto L_0x001c
            r1 = 4096(0x1000, float:5.74E-42)
            if (r0 != r1) goto L_0x0004
        L_0x001c:
            r2 = 1
            return r2
        L_0x001e:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rqj.d(java.util.List):boolean");
    }

    public static boolean f(int i, List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Integer) it.next()).intValue() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean g(int i, List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if ((((Integer) it.next()).intValue() & i) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(int i, String str, String str2) {
        if (this.e == null) {
            this.e = new ArrayList();
        }
        chd chd = new chd(str, i, str2, -1, 1);
        chd.g.add(Integer.valueOf(i));
        chd.h.add(str2);
        this.e.add(chd);
    }

    public final int b() {
        ArrayList arrayList = this.f9581a;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        return this.f9581a.size();
    }

    public final boolean c(String str) {
        ArrayList arrayList = this.b;
        if (!(arrayList == null || arrayList.isEmpty() || str == null)) {
            for (int i = 0; i < this.b.size(); i++) {
                if (d((List) this.b.get(i)) && ((String) this.f9581a.get(i)).equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e() {
        for (int i = 0; i < this.b.size(); i++) {
            if (((List) this.b.get(i)).stream().anyMatch(new t9i(1))) {
                HashMap<String, List<Integer>> hashMap = ibi.b;
                if (ibi.a.a((String) this.f9581a.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean h(String str) {
        upl upl = this.g;
        if (!(upl == null || upl.a() == null)) {
            for (upl.a aVar : this.g.a()) {
                if (aVar.f10932a.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentData{terms=");
        sb.append(this.f9581a);
        sb.append(", tdfTerms=");
        sb.append(this.g);
        sb.append(", termEntityTypes=");
        sb.append(this.b);
        sb.append(", termEntityValues=");
        sb.append(this.c);
        sb.append(", termWordClasses=");
        sb.append(this.d);
        sb.append(", nerEntities=");
        sb.append(this.e);
        sb.append(", showName='");
        sb.append(this.i);
        sb.append("', labelCount=");
        sb.append(this.j);
        sb.append(", albumCount=");
        sb.append(this.k);
        sb.append(", locationCount=");
        sb.append(this.l);
        sb.append(", dateTimeCount=");
        sb.append(this.m);
        sb.append(", stopWordCount=");
        sb.append(this.n);
        sb.append(", personCount=");
        sb.append(this.o);
        sb.append(", abnormalCount=");
        sb.append(this.p);
        sb.append(", sensitiveCount=");
        sb.append(this.q);
        sb.append(", sensitiveOnlyCount=");
        return kj1.a(sb, this.r, '}');
    }
}
