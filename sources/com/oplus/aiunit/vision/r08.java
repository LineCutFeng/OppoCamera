package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kz7;
import com.oplus.aiunit.vision.zd6;

/* compiled from: FilterSheet.java */
/* loaded from: classes10.dex */
public final class r08 extends xri<yz7> {
    public kz7 t;

    /* compiled from: FilterSheet.java */
    /* loaded from: classes10.dex */
    public class a {
    }

    public r08() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.xri, com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        kz7 kz7 = new kz7(this.f, this.b.getResources());
        this.t = kz7;
        zd6 zd6 = this.e;
        if (zd6 instanceof di6) {
            pe6 pe6 = zd6.h;
            if (pe6 instanceof ii6) {
                ((ii6) pe6).getClass();
                a aVar = new a();
                synchronized (kz7) {
                    if (!kz7.f6556a.contains(aVar)) {
                        kz7.f6556a.add(aVar);
                    }
                }
                kz7 kz72 = this.t;
                vn6 vn6 = this.c;
                synchronized (kz72) {
                    kg8.e("FilterManager", "loadFilters", null);
                    if (kz72.e == 0) {
                        kz72.e = 1;
                        if (vn6 == null) {
                            kg8.K("FilterManager", "loadMicroBitmap, cacheManager is null!", null);
                        } else {
                            if (kz72.b.c(new kz7.a(vn6, kz72.d), new jz7(kz72)) == null) {
                                kz72.e = 3;
                                kg8.K("FilterManager", "loadMicroBitmap, future is null!", null);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        return super.L(bVar);
    }

    @Override // com.oplus.aiunit.vision.xri
    public final boolean a0(yyl yyl, yri yri) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.xri
    public final void b0() {
        this.r = new yz7(this.f);
    }

    @Override // com.oplus.aiunit.vision.xri, com.oplus.aiunit.vision.ljk
    public final String x() {
        return "FilterSheet";
    }

    @Override // com.oplus.aiunit.vision.xri
    public final void c0() {
    }
}
