package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiCompositionSection.kt */
/* loaded from: classes10.dex */
public final class fz implements kz2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AiCompositionSection f4346a;

    public fz(AiCompositionSection aiCompositionSection) {
        this.f4346a = aiCompositionSection;
    }

    @Override // com.oplus.aiunit.vision.kz2
    public final void a(AiCompositionCapsuleView aiCompositionCapsuleView) {
        Intrinsics.checkNotNullParameter(aiCompositionCapsuleView, "v");
        doj doj = AiCompositionSection.Q;
        this.f4346a.u0(aiCompositionCapsuleView);
    }

    @Override // com.oplus.aiunit.vision.kz2
    public final void b(AiCompositionCapsuleView aiCompositionCapsuleView) {
        Intrinsics.checkNotNullParameter(aiCompositionCapsuleView, "v");
        this.f4346a.f0(aiCompositionCapsuleView, null);
    }
}
