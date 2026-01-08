package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;

/* compiled from: AIGraffitiSection.kt */
/* loaded from: classes10.dex */
public final class xc implements EditorCompareButton.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIGraffitiSection f12047a;

    public xc(AIGraffitiSection aIGraffitiSection) {
        this.f12047a = aIGraffitiSection;
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorCompareButton.a
    public final void a() {
        doj doj = AIGraffitiSection.e0;
        han.e(this.f12047a.j, "OperatingVM/CompareTarget", CompareTarget.PreEffect);
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorCompareButton.a
    public final void c() {
        doj doj = AIGraffitiSection.e0;
        han.e(this.f12047a.j, "OperatingVM/CompareTarget", CompareTarget.RecoverEffect);
    }
}
