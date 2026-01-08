package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.chip.COUIChipGroup;
import com.oplus.aiunit.vision.y3l;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederVM;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class zj2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13020a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zj2(Object obj, int i) {
        this.f13020a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y27 V;
        int i = this.f13020a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUIChipGroup) obj).lambda$createCollapsableChip$3(view);
                return;
            case 1:
                PrivacyStatementContentFragment privacyStatementContentFragment = (PrivacyStatementContentFragment) obj;
                int i2 = PrivacyStatementContentFragment.X;
                Intrinsics.checkNotNullParameter(privacyStatementContentFragment, "this$0");
                privacyStatementContentFragment.getClass();
                return;
            case 2:
                zg6 zg6 = (zg6) obj;
                if (!zg6.R.s() && (V = ((ug6) zg6.p).V()) != null) {
                    V.b0();
                    return;
                }
                return;
            default:
                EditorSpeederUIController editorSpeederUIController = (EditorSpeederUIController) obj;
                Intrinsics.checkNotNullParameter(editorSpeederUIController, "this$0");
                EditorSpeederVM q0 = editorSpeederUIController.q0();
                ipa ipa = editorSpeederUIController.Q;
                q0.getClass();
                q0.A(ipa, y3l.a.b(0.0d, 3), true);
                q0.I(false);
                return;
        }
    }
}
