package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import java.util.ArrayList;

/* compiled from: SidePaneFragment.kt */
/* loaded from: classes5.dex */
public final class wlk extends lk {
    public final ArrayList b;

    public wlk(SidePaneFragment sidePaneFragment) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(sidePaneFragment.F3());
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
