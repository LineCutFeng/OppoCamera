package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateStateView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class h27 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4890a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h27(int i, Object obj, Object obj2) {
        this.f4890a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gmd<Unit> gmd;
        int i = this.f4890a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                EliminateStateView eliminateStateView = (EliminateStateView) obj2;
                EliminateSection eliminateSection = (EliminateSection) obj;
                doj doj = EliminateSection.g0;
                Intrinsics.checkNotNullParameter(eliminateStateView, "$eliminateStateView");
                Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
                if (e8k.g()) {
                    kg8.b("EliminateSection", 3, "eliminateStateView is fast click");
                    return;
                } else if (!eliminateStateView.s()) {
                    gmd<Unit> gmd2 = eliminateSection.Y;
                    if (gmd2 != null) {
                        gmd2.a(new Object[0]);
                        return;
                    }
                    return;
                } else if (!eliminateSection.i0().f.a() && (gmd = eliminateSection.Z) != null) {
                    gmd.a(new Object[0]);
                    return;
                } else {
                    return;
                }
            default:
                Toolkit.resetExtraMenuDialog$lambda$17$lambda$16$lambda$14((l75) obj2, (View) obj, view);
                return;
        }
    }
}
