package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class m27 implements ptb<cue> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EliminateSection f7018a;

    public m27(EliminateSection eliminateSection) {
        this.f7018a = eliminateSection;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.ptb
    public final void a(cue cue) {
        cue cue2 = cue;
        Intrinsics.checkNotNullParameter(cue2, "passerbyStatus");
        kg8.c("EliminateSection", 3, new k27(cue2));
        EliminateSection eliminateSection = this.f7018a;
        EliminateSection.z0(eliminateSection, cue2);
        EliminateSection.x0(eliminateSection, cue2.f2997a);
        EliminateSection.y0(eliminateSection, cue2, false);
        eliminateSection.G0();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.ptb
    public final long b(cue cue) {
        qca detectEffect;
        cue cue2 = cue;
        Intrinsics.checkNotNullParameter(cue2, "passerbyStatus");
        kg8.c("EliminateSection", 3, new l27(cue2));
        doj doj = EliminateSection.g0;
        EliminateSection eliminateSection = this.f7018a;
        eliminateSection.N0(false);
        AIEliminateEffectView aIEliminateEffectView = eliminateSection.y;
        if (aIEliminateEffectView == null || (detectEffect = aIEliminateEffectView.getDetectEffect()) == null) {
            return 500;
        }
        detectEffect.c();
        return 500;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.ptb
    public final void c(cue cue) {
        cue cue2 = cue;
        Intrinsics.checkNotNullParameter(cue2, "passerbyStatus");
        kg8.c("EliminateSection", 3, new j27(cue2));
        zte zte = cue2.b;
        EliminateSection eliminateSection = this.f7018a;
        if (zte == null || !zte.f13133a) {
            EliminateSection.z0(eliminateSection, cue2);
        }
        EliminateSection.x0(eliminateSection, cue2.f2997a);
        EliminateSection.y0(eliminateSection, cue2, true);
    }
}
