package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import kotlin.Unit;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class o27 implements r07 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EliminateSection f7875a;

    public o27(EliminateSection eliminateSection) {
        this.f7875a = eliminateSection;
    }

    @Override // com.oplus.aiunit.vision.r07
    public final void a() {
        kg8.e("EliminateSection", "onCompleteAnimationEnd", null);
        gmd<Unit> gmd = this.f7875a.c0;
        if (gmd != null) {
            gmd.a(new Object[0]);
        }
    }

    @Override // com.oplus.aiunit.vision.r07
    public final void b(int i) {
        bm9.a("onBitmapInfoError, error code:", i, "EliminateSection", null);
    }

    @Override // com.oplus.aiunit.vision.r07
    public final void c() {
        kg8.e("EliminateSection", "onPreCompleteLayerShow", null);
        gmd<Unit> gmd = this.f7875a.b0;
        if (gmd != null) {
            gmd.a(new Object[0]);
        }
    }
}
