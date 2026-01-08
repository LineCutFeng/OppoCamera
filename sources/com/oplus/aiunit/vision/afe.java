package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.naj;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class afe implements naj.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f1912a;

    public afe(f fVar) {
        this.f1912a = fVar;
    }

    @Override // com.oplus.aiunit.vision.naj.b
    public final void b(boolean z) {
        nl.f("[getSaveDialogActionCallback] overwrite original clicked. isChecked=", z, "OperatingVM", null);
        f fVar = this.f1912a;
        if (z) {
            f.t(fVar, 0);
        }
        fVar.J(0);
        fVar.x = 0;
    }

    @Override // com.oplus.aiunit.vision.naj.b
    public final void c(boolean z) {
        nl.f("[getSaveDialogActionCallback] as new clicked. isChecked=", z, "OperatingVM", null);
        f fVar = this.f1912a;
        if (z) {
            f.t(fVar, 1);
        }
        fVar.J(1);
        fVar.x = 1;
    }

    @Override // com.oplus.aiunit.vision.naj.b
    public final void a() {
    }
}
