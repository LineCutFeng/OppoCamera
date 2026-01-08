package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FilterDeleteSet.java */
@Deprecated
/* loaded from: classes8.dex */
public final class yy7 extends wmc implements qs4 {
    public final wmc q;
    public final ArrayList<b> r = new ArrayList<>();
    public ArrayList<a> s = new ArrayList<>();
    public int t;

    /* compiled from: FilterDeleteSet.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f12766a;

        public a() {
            throw null;
        }

        public final String toString() {
            return cic.a(new StringBuilder("["), this.f12766a, ", null]");
        }
    }

    /* compiled from: FilterDeleteSet.java */
    /* loaded from: classes8.dex */
    public static class b {
    }

    public yy7(fue fue, wmc wmc) {
        super(-1);
        String u;
        this.q = wmc;
        wmc.Y(this);
        if (wmc instanceof shc) {
            shc shc = (shc) wmc;
            boolean e = e01.j().e();
            if (!(e == shc.r0() || (u = shc.u(e)) == null)) {
                shc.D0(u);
            }
        }
        new ArrayList();
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.q.E();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final Uri[] F(int i, int i2) {
        return this.q.F(i, i2);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String G() {
        return this.q.G();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        if (i2 <= 0) {
            return new ArrayList();
        }
        int i3 = (i + i2) - 1;
        int size = this.s.size();
        int i4 = 0;
        while (i4 < size && this.s.get(i4).f12766a - i4 <= i) {
            i4++;
        }
        int i5 = i4;
        while (i5 < size && this.s.get(i5).f12766a - i5 <= i3) {
            i5++;
        }
        int i6 = i + i4;
        List<qlc> M = this.q.M(i6, (i5 - i4) + i2);
        while (true) {
            i5--;
            if (i5 < i4) {
                return M;
            }
            if (this.s.get(i5).f12766a - i6 >= 0) {
                M.size();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "FilterDeleteSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean T() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final long a0() {
        boolean z;
        if (this.q.a0() > this.f13572a) {
            z = true;
        } else {
            z = false;
        }
        synchronized (this.r) {
            if (!z) {
                try {
                    if (this.r.isEmpty()) {
                        return this.f13572a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < this.r.size(); i++) {
                this.r.get(i).getClass();
            }
            this.r.clear();
            if (!this.s.isEmpty()) {
                int i2 = this.s.get(0).f12766a;
                int i3 = i2;
                for (int i4 = 1; i4 < this.s.size(); i4++) {
                    a aVar = this.s.get(i4);
                    i2 = Math.min(aVar.f12766a, i2);
                    i3 = Math.max(aVar.f12766a, i3);
                }
                int q = this.q.q();
                int size = this.s.size();
                int max = Math.max((i2 - 5) - size, 0);
                List<qlc> M = this.q.M(max, Math.min((i3 + 5) + size, q) - max);
                ArrayList<a> arrayList = new ArrayList<>();
                for (int i5 = 0; i5 < M.size(); i5++) {
                    qlc qlc = M.get(i5);
                    if (qlc != null) {
                        fue fue = qlc.b;
                        int i6 = 0;
                        while (true) {
                            if (i6 < this.s.size()) {
                                a aVar2 = this.s.get(i6);
                                aVar2.getClass();
                                if (fue.equals(null)) {
                                    aVar2.f12766a = max + i5;
                                    arrayList.add(aVar2);
                                    this.s.remove(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                this.s = arrayList;
            }
            this.t = this.q.q() - this.s.size();
            long k = MediaObject.k();
            this.f13572a = k;
            return k;
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int q() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String t() {
        return this.q.t();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String v() {
        return this.q.v();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int x(fue fue, int i) {
        Iterator<a> it = this.s.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (fue.equals(null)) {
                return -1;
            }
        }
        return this.q.x(fue, i);
    }
}
