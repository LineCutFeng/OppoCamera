package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.Unit;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class ufe implements dee {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f10791a;
    public final /* synthetic */ gmd<Unit> b;

    public ufe(f fVar, gmd<Unit> gmd) {
        this.f10791a = fVar;
        this.b = gmd;
    }

    @Override // com.oplus.aiunit.vision.dee
    public final void onResult(boolean z) {
        nl.f("[redo] onResult: isConsumed: ", z, "OperatingVM", null);
        f fVar = this.f10791a;
        if (!z) {
            fVar.getClass();
            fVar.f.g(new ofe(fVar));
            fVar.T();
        }
        xpa xpa = fVar.c;
        if (xpa != null) {
            xpa.m("OperatingAction/Redo", this.b);
        }
    }
}
