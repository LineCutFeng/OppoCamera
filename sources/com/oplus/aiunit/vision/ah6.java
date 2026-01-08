package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;

/* compiled from: EditorEliminateUIController.java */
/* loaded from: classes10.dex */
public final class ah6 implements ptb<cue> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zg6 f1928a;

    public ah6(zg6 zg6) {
        this.f1928a = zg6;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.ptb
    public final void a(cue cue) {
        cue cue2 = cue;
        kg8.e("EditorEliminateUIController", "onLoadingSkip status:" + cue2, null);
        zg6 zg6 = this.f1928a;
        if (zg6.u) {
            kg8.e("EditorEliminateUIController", "onLoadingSkip should stop next action, currentEliminateType:" + zg6.U, null);
            return;
        }
        zg6.z0(zg6, cue2.f2997a);
        zg6.K0(cue2);
        zg6.A0(zg6, cue2, false);
        zg6.E0();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.ptb
    public final long b(cue cue) {
        kg8.e("EditorEliminateUIController", "onLoadingStart status:" + cue, null);
        zg6 zg6 = this.f1928a;
        if (zg6.u || zg6.U != EliminateType.PASSERBY) {
            kg8.e("EditorEliminateUIController", "onLoadingStart should stop next action, currentEliminateType:" + zg6.U, null);
            return 0;
        }
        zg6.N0(false);
        zg6.G.getDetectEffect().c();
        return 500;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.ptb
    public final void c(cue cue) {
        cue cue2 = cue;
        kg8.e("EditorEliminateUIController", "onLoadingEnd status:" + cue2, null);
        zg6 zg6 = this.f1928a;
        if (zg6.u) {
            kg8.e("EditorEliminateUIController", "onLoadingEnd should stop next action, currentEliminateType:" + zg6.U, null);
            return;
        }
        zte zte = cue2.b;
        if (zte == null || !zte.f13133a) {
            zg6.K0(cue2);
        }
        zg6.z0(zg6, cue2.f2997a);
        zg6.A0(zg6, cue2, true);
    }
}
