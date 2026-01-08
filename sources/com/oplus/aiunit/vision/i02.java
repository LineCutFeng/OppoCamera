package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.HashMap;

/* compiled from: BeautySheet.java */
/* loaded from: classes10.dex */
public final class i02 extends mp {
    public sok x;
    public a02 y;

    /* compiled from: BeautySheet.java */
    /* loaded from: classes10.dex */
    public static class a implements re8.a {

        /* renamed from: a  reason: collision with root package name */
        public final i02 f5303a;

        public a(i02 i02) {
            this.f5303a = i02;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            if (this.f5303a != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            if (cVar.b) {
                return null;
            }
            this.f5303a.v.d();
            return null;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return false;
        }
    }

    public i02() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        super.D();
        this.c.e();
    }

    @Override // com.oplus.aiunit.vision.mp, com.oplus.aiunit.vision.ljk
    public final void F() {
        tz1 tz1 = new tz1(this.f);
        this.v = tz1;
        tz1.c();
        super.F();
        sok sok = new sok(this);
        this.x = sok;
        tz1 tz12 = this.v;
        tz12.d = sok;
        tz12.f(this.c);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        kae kae;
        super.G();
        this.f.a(new a(this));
        a02 a02 = this.y;
        synchronized (a02) {
            kae = a02.f;
        }
        if (kae == this) {
            this.y.g(null);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void H(re8.c cVar) {
        yyl yyl;
        BeautyEntry beautyEntry;
        HashMap hashMap;
        s(cVar);
        if (this.y != null) {
            sz1 sz1 = this.u;
            if (sz1 != null) {
                sz1.f();
            }
            this.y.c(null, 0, 0);
        }
        kg8.e("BeautySheet", "resumeJob: Doing resume job, mProcessor: " + this.y + ", mTexture:" + this.g + ", mEntry:" + this.r + ", mBeautyLevelMap" + this.s, null);
        a02 a02 = this.y;
        if (a02 != null && (yyl = this.g) != null && (beautyEntry = this.r) != null && (hashMap = this.s) != null) {
            a02.k(this.u, yyl, beautyEntry, hashMap, this);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void J() {
        this.p = null;
        a02 a02 = this.y;
        if (a02 != null) {
            a02.f();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void O() {
        V();
        a02 a02 = this.y;
        if (a02 != null) {
            a02.j();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void S() {
        super.S();
        this.v.d = this.x;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x006c  */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int T(com.oplus.aiunit.vision.zd6.b r13) {
        /*
            r12 = this;
            boolean r0 = r12.B()
            r1 = 0
            if (r0 == 0) goto L_0x0073
            com.oplus.aiunit.vision.vn6 r0 = r12.c
            com.oplus.aiunit.vision.vn6$g r2 = r0.b
            com.oplus.aiunit.vision.yyl r2 = r2.e
            android.graphics.Bitmap r0 = r0.j()
            if (r0 == 0) goto L_0x0018
            com.oplus.aiunit.vision.yyl r2 = new com.oplus.aiunit.vision.yyl
            r2.<init>(r0)
        L_0x0018:
            r6 = r2
            r2 = 1
            if (r0 != 0) goto L_0x001e
            r0 = r2
            goto L_0x001f
        L_0x001e:
            r0 = r1
        L_0x001f:
            com.oplus.aiunit.vision.jp r9 = new com.oplus.aiunit.vision.jp
            r9.<init>(r0, r13)
            java.util.HashMap r0 = r12.s
            com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry r3 = r12.r
            r4 = 0
            if (r3 != 0) goto L_0x0033
            java.lang.String r0 = "BeautySheet"
            java.lang.String r2 = "doSaveJob, mEntry is null!"
            com.oplus.aiunit.vision.kg8.K(r0, r2, r4)
            goto L_0x0057
        L_0x0033:
            com.oplus.aiunit.vision.a02 r3 = r12.y
            if (r3 != 0) goto L_0x003f
            java.lang.String r0 = "BeautySheet"
            java.lang.String r2 = "doSaveJob, mProcessor is NULL!"
            com.oplus.aiunit.vision.kg8.o(r0, r2, r4)
            goto L_0x0057
        L_0x003f:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>(r0)
            com.oplus.aiunit.vision.a02 r0 = r12.y
            com.oplus.aiunit.vision.sz1 r5 = r12.u
            com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry r7 = r12.r
            monitor-enter(r0)
            com.oplus.gallery.pictureeditorpage.base.processor.beauty.a r3 = r0.i     // Catch: all -> 0x0070
            if (r3 != 0) goto L_0x0059
            java.lang.String r2 = "BeautyProcessor"
            java.lang.String r3 = "doSaveJob, BeautyEngine is null!"
            com.oplus.aiunit.vision.kg8.K(r2, r3, r4)     // Catch: all -> 0x0070
            monitor-exit(r0)
        L_0x0057:
            r2 = r1
            goto L_0x006a
        L_0x0059:
            r0.d()     // Catch: all -> 0x0070
            com.oplus.aiunit.vision.rtl r10 = r0.c     // Catch: all -> 0x0070
            com.oplus.gallery.pictureeditorpage.base.processor.beauty.b r11 = new com.oplus.gallery.pictureeditorpage.base.processor.beauty.b     // Catch: all -> 0x0070
            com.oplus.gallery.pictureeditorpage.base.processor.beauty.a r4 = r0.i     // Catch: all -> 0x0070
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: all -> 0x0070
            r10.b(r11, r9)     // Catch: all -> 0x0070
            monitor-exit(r0)
        L_0x006a:
            if (r2 != 0) goto L_0x007d
            r12.q(r13, r1)
            goto L_0x007d
        L_0x0070:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        L_0x0073:
            com.oplus.aiunit.vision.yyl r0 = r12.g
            com.oplus.aiunit.vision.kp r2 = new com.oplus.aiunit.vision.kp
            r2.<init>(r12, r13)
            r12.Y(r0, r2)
        L_0x007d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i02.T(com.oplus.aiunit.vision.zd6$b):int");
    }

    @Override // com.oplus.aiunit.vision.mp
    public final void a0(BeautyEntry beautyEntry, HashMap hashMap) {
        if (beautyEntry == null) {
            kg8.o("BeautySheet", "doJob: entry is NULL!", null);
        } else if (this.y == null) {
            kg8.o("BeautySheet", "doJob, mProcessor is NULL!", null);
        } else {
            this.y.k(this.u, this.g, beautyEntry, new HashMap(hashMap), this);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void q(zd6.b bVar, boolean z) {
        super.q(bVar, z);
        this.c.e();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
        yyl yyl;
        if (this.h) {
            yyl = this.c.f(cVar, this.l);
        } else {
            yyl = this.c.d();
        }
        if (yyl != null) {
            this.g = yyl;
            this.d.d0(yyl);
            return;
        }
        kg8.e("BeautySheet", "generateTexture, postEffectTexture is null!", null);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final Bitmap v() {
        Bitmap j = this.c.j();
        if (this.h && j != null) {
            int i = this.l;
            if (i <= 0) {
                i = wp4.c.f11804a;
            }
            j = w52.w(j, i, true);
        }
        if (j != null) {
            this.e.J(true);
        }
        return j;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "BeautySheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        if (this.r == null || this.t.size() <= 0) {
            return false;
        }
        if (this.r.d()) {
            return true;
        }
        for (BeautyEntry beautyEntry : this.t.keySet()) {
            if (beautyEntry != null && beautyEntry.d()) {
                return true;
            }
        }
        return false;
    }
}
