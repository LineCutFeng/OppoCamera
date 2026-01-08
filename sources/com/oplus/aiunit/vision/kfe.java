package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.Unit;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class kfe implements lj1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f6288a;
    public final /* synthetic */ gmd<Unit> b;

    public kfe(f fVar, gmd<Unit> gmd) {
        this.f6288a = fVar;
        this.b = gmd;
    }

    @Override // com.oplus.aiunit.vision.lj1
    public final void a() {
        f fVar = this.f6288a;
        xpa xpa = fVar.c;
        if (xpa != null) {
            xpa.m("OperatingAction/BackKey", this.b);
        }
        fVar.x();
    }
}
