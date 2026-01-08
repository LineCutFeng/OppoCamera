package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.Unit;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class xfe implements dee {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f12094a;
    public final /* synthetic */ gmd<Unit> b;

    public xfe(f fVar, gmd<Unit> gmd) {
        this.f12094a = fVar;
        this.b = gmd;
    }

    @Override // com.oplus.aiunit.vision.dee
    public final void onResult(boolean z) {
        nl.f("[undo] onResult: isConsumed: ", z, "OperatingVM", null);
        f fVar = this.f12094a;
        if (!z) {
            fVar.getClass();
            pfe pfe = new pfe(fVar);
            yde s = fVar.f.a();
            if (s != null) {
                fVar.P(s, true);
                fVar.M(null, "performUndo");
                pfe.invoke();
            }
        }
        xpa xpa = fVar.c;
        if (xpa != null) {
            xpa.m("OperatingAction/Undo", this.b);
        }
    }
}
