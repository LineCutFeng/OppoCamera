package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterAdapter;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ez implements FilterAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AiCompositionSection f3899a;

    public /* synthetic */ ez(AiCompositionSection aiCompositionSection) {
        this.f3899a = aiCompositionSection;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterAdapter.a
    public final void a(int i) {
        doj doj = AiCompositionSection.Q;
        AiCompositionSection aiCompositionSection = this.f3899a;
        Intrinsics.checkNotNullParameter(aiCompositionSection, "this$0");
        kg8.c("AiCompositionSection", 3, new hz(i));
        gmd<Unit> gmd = aiCompositionSection.s;
        if (gmd != null) {
            gmd.a(Integer.valueOf(i));
        }
    }
}
