package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.Unit;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class vfe implements dee {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f11237a;
    public final /* synthetic */ gmd<Unit> b;

    public vfe(f fVar, gmd<Unit> gmd) {
        this.f11237a = fVar;
        this.b = gmd;
    }

    @Override // com.oplus.aiunit.vision.dee
    public final void onResult(boolean z) {
        u4c.a("[restore] onResult: isSuccess = ", z, "OperatingVM", 5);
        f fVar = this.f11237a;
        if (z) {
            fVar.B();
        }
        xpa xpa = fVar.c;
        if (xpa != null) {
            xpa.m("OperatingAction/Restore", this.b);
        }
    }
}
