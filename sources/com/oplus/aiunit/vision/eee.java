package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;

/* compiled from: OperatingSection.kt */
/* loaded from: classes10.dex */
public final class eee implements EditorCompareButton.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperatingSection f3649a;

    public eee(OperatingSection operatingSection) {
        this.f3649a = operatingSection;
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorCompareButton.a
    public final void a() {
        doj doj = OperatingSection.x;
        han.e(this.f3649a.j, "OperatingVM/CompareTarget", CompareTarget.PreEffect);
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorCompareButton.a
    public final void c() {
        doj doj = OperatingSection.x;
        han.e(this.f3649a.j, "OperatingVM/CompareTarget", CompareTarget.RecoverEffect);
    }
}
