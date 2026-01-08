package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.MainTabToolbar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ToolbarTitleElement.kt */
/* loaded from: classes8.dex */
public final class ajm extends bz1 {
    public final MainTabToolbar l;
    public final float m = this.c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ajm(MainTabToolbar mainTabToolbar, gnb gnb) {
        super(gnb);
        Intrinsics.checkNotNullParameter(mainTabToolbar, "toolbar");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.l = mainTabToolbar;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final float b() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void j(int i) {
        MainTabToolbar.j(this.l, i);
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void k(int i) {
        MainTabToolbar.j(this.l, i);
    }
}
