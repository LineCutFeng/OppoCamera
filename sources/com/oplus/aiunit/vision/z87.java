package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.util.HashMap;

/* compiled from: EnhanceAdjustmentJob.java */
/* loaded from: classes10.dex */
public final class z87 extends nri {
    public final wf1 e;
    public final AdjustEntry f;
    public final HashMap g;

    public z87(yyl yyl, gri gri, AdjustEntry adjustEntry, HashMap hashMap, wf1 wf1) {
        super(yyl, gri);
        this.g = new HashMap();
        f(hashMap);
        this.e = wf1;
        this.f = adjustEntry;
    }

    @Override // com.oplus.aiunit.vision.nri
    public final boolean c() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.nri
    public final void d() {
        float f;
        HashMap hashMap;
        super.d();
        AdjustEntry adjustEntry = this.f;
        if (adjustEntry != null) {
            boolean z = this.d;
            HashMap hashMap2 = this.c;
            HashMap hashMap3 = this.g;
            if (!z && adjustEntry.b().equals(Const.KEY_ADJUSTMENT_AUTO)) {
                if (adjustEntry.h == AdjustEntry.AdjustState.DISABLE) {
                    f = adjustEntry.a(adjustEntry.e);
                } else {
                    f = adjustEntry.a(adjustEntry.f);
                }
                if (hashMap3 != null) {
                    hashMap2.putAll(hashMap3);
                }
                kg8.e("EnhanceAdjustmentJob", "enhanceFace value: " + f, null);
                gri gri = this.b;
                wf1 wf1 = this.e;
                if (wf1 == null || (hashMap = wf1.f11671a) == null || hashMap.isEmpty() || wf1.b <= 0) {
                    gri.getClass();
                } else {
                    gri.getClass();
                }
                if (hashMap3.containsKey("clarity")) {
                    hashMap3.get("clarity");
                    throw null;
                }
                throw null;
            } else if (hashMap3 != null) {
                hashMap2.putAll(hashMap3);
            }
        }
    }

    public final void f(HashMap hashMap) {
        if (hashMap != null) {
            try {
                this.g.putAll(hashMap);
            } catch (Exception e) {
                r6o.a("updateAdjustState: ", e, "EnhanceAdjustmentJob", null);
            }
        }
    }

    public z87(yyl yyl, gri gri, HashMap hashMap) {
        super(yyl, gri, 0);
        this.g = new HashMap();
        f(hashMap);
        this.e = null;
        this.f = null;
    }
}
