package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MediaAlbumSet.java */
/* loaded from: classes8.dex */
public abstract class uhc extends wmc {
    public boolean q = true;

    public uhc(long j) {
        super(j);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        List<wmc> O = O(0, P());
        if (O != null && O.size() > 0) {
            for (wmc wmc : O) {
                arrayList.add(wmc.b);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean T() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public synchronized long a0() {
        if (S()) {
            this.n = true;
            h0();
            this.f13572a = MediaObject.k();
        }
        return this.f13572a;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int q() {
        return P();
    }

    public void h0() {
    }
}
