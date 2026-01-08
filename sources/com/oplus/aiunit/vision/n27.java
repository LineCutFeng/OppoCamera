package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class n27 implements ukb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EliminateSection f7413a;

    public n27(EliminateSection eliminateSection) {
        this.f7413a = eliminateSection;
    }

    @Override // com.oplus.aiunit.vision.ukb
    public final void a() {
        kg8.e("EliminateSection", "onLayerDetectedAnimationEnd", null);
        EliminateSection eliminateSection = this.f7413a;
        am2 am2 = new am2(eliminateSection, 6);
        doj doj = EliminateSection.g0;
        eliminateSection.s0(am2);
    }
}
