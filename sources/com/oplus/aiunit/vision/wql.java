package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.coloros.gallery3d.R;
import com.oplus.gallery.basebiz.widget.MainTabToolbar;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class wql extends ohm {
    public final int o = bz1.h.getValue().intValue();
    public final int p;

    public wql(MainTabToolbar mainTabToolbar, Drawable drawable, gnb gnb) {
        super(drawable, (gja) gnb, false, 12);
        this.p = mainTabToolbar.getContext().getColor(R.color.coui_color_primary_neutral);
    }

    @Override // com.oplus.aiunit.vision.ohm, com.oplus.aiunit.vision.bz1
    public final int h() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final int i() {
        return this.o;
    }
}
