package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: AdjustmentSheet.java */
/* loaded from: classes10.dex */
public final class cw extends xri<xv> {
    public wf1 w;
    public final HashMap t = new HashMap();
    public final HashMap u = new HashMap();
    public AdjustEntry v = null;
    public final aw x = new aw(this);

    public cw() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        super.D();
        pe6 pe6 = this.e.h;
        if (pe6 instanceof nb6) {
            pe6.getClass();
        }
    }

    @Override // com.oplus.aiunit.vision.xri, com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        zd6 zd6 = this.e;
        if (zd6 instanceof kb6) {
            pe6 pe6 = zd6.h;
            if (pe6 instanceof nb6) {
                ((nb6) pe6).A = new vnk(this);
            }
            this.f.c(new rsb(this.b.v0().getApplicationContext(), this.c), new na1.c() { // from class: com.oplus.aiunit.vision.bw
                @Override // com.oplus.aiunit.vision.na1.c
                public final void a(Object obj) {
                    int i;
                    cw cwVar = cw.this;
                    cwVar.w = (wf1) obj;
                    StringBuilder sb = new StringBuilder("detectFace faceCount: ");
                    wf1 wf1 = cwVar.w;
                    if (wf1 != null) {
                        i = wf1.b;
                    } else {
                        i = 0;
                    }
                    d3c.a(sb, i, "AdjustmentSheet", null);
                    if (!cwVar.o) {
                        kg8.K("AdjustmentSheet", "detectFace, Nonactive Sheet, ignore!", null);
                    }
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        return super.L(bVar);
    }

    @Override // com.oplus.aiunit.vision.xri
    public final boolean a0(yyl yyl, yri yri) {
        xv xvVar = (xv) this.r;
        HashMap hashMap = this.t;
        xvVar.d();
        xvVar.c.b(new z87(yyl, xvVar.i, hashMap), yri);
        return true;
    }

    @Override // com.oplus.aiunit.vision.xri
    public final void b0() {
        this.r = new xv(this.f);
    }

    @Override // com.oplus.aiunit.vision.xri
    public final void c0() {
        d0(this.v);
    }

    public final void d0(AdjustEntry adjustEntry) {
        if (adjustEntry != null && this.g != null) {
            String b = adjustEntry.b();
            boolean equals = b.equals(Const.KEY_ADJUSTMENT_AUTO);
            HashMap hashMap = this.t;
            if (equals) {
                xv xvVar = (xv) this.r;
                z87 z87 = new z87(this.g, xvVar.i, adjustEntry, hashMap, this.w);
                new WeakReference(this.x);
                xvVar.i(z87);
                return;
            }
            if (adjustEntry.h == AdjustEntry.AdjustState.DISABLE) {
                hashMap.put(b, Float.valueOf(adjustEntry.a(adjustEntry.e)));
            } else {
                float a2 = adjustEntry.a(adjustEntry.f);
                if (b.equals(Const.KEY_ADJUSTMENT_VIGNETTE)) {
                    a2 = -a2;
                }
                hashMap.put(b, Float.valueOf(a2));
            }
            xv xvVar2 = (xv) this.r;
            z87 z872 = new z87(this.g, xvVar2.i, adjustEntry, hashMap, null);
            new WeakReference(null);
            xvVar2.i(z872);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0027 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0054 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0030 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean z() {
        /*
            r5 = this;
            com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry r0 = r5.v
            r1 = 0
            if (r0 == 0) goto L_0x0055
            java.util.HashMap r0 = r5.u
            int r2 = r0.size()
            if (r2 > 0) goto L_0x000e
            goto L_0x0055
        L_0x000e:
            com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry r5 = r5.v
            com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry$AdjustState r2 = r5.h
            com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry$AdjustState r3 = com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry.AdjustState.DISABLE
            r4 = 1
            if (r2 == r3) goto L_0x0024
            int r2 = r5.e
            int r5 = r5.f
            if (r2 == r5) goto L_0x001f
            r5 = r4
            goto L_0x0020
        L_0x001f:
            r5 = r1
        L_0x0020:
            if (r5 == 0) goto L_0x0024
            r5 = r4
            goto L_0x0025
        L_0x0024:
            r5 = r1
        L_0x0025:
            if (r5 == 0) goto L_0x0028
            return r4
        L_0x0028:
            java.util.Collection r5 = r0.values()
            java.util.Iterator r5 = r5.iterator()
        L_0x0030:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0055
            java.lang.Object r0 = r5.next()
            com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry r0 = (com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry) r0
            if (r0 == 0) goto L_0x0030
            com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry$AdjustState r2 = r0.h
            com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry$AdjustState r3 = com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry.AdjustState.DISABLE
            if (r2 == r3) goto L_0x0051
            int r2 = r0.e
            int r0 = r0.f
            if (r2 == r0) goto L_0x004c
            r0 = r4
            goto L_0x004d
        L_0x004c:
            r0 = r1
        L_0x004d:
            if (r0 == 0) goto L_0x0051
            r0 = r4
            goto L_0x0052
        L_0x0051:
            r0 = r1
        L_0x0052:
            if (r0 == 0) goto L_0x0030
            return r4
        L_0x0055:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cw.z():boolean");
    }
}
