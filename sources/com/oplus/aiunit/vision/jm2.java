package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.aiunit.vision.lyh;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.ui.NotifyJumpToRecyclerFragment;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdStatus;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdVmAction;
import com.oplus.gallery.sharepage.moreshare.AllItemPanelFragment;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jm2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5951a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jm2(Object obj, int i) {
        this.f5951a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2 = this.f5951a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                COUIUserStatementDialog.initMINIView$lambda$25$lambda$24((COUIUserStatementDialog) obj, view);
                return;
            case 1:
                BaseActivity baseActivity = (BaseActivity) obj;
                int i3 = NotifyJumpToRecyclerFragment.E;
                Intrinsics.checkNotNullParameter(baseActivity, "$activity");
                baseActivity.onBackPressed();
                return;
            case 2:
                AihdSection aihdSection = (AihdSection) obj;
                doj doj = AihdSection.B;
                Intrinsics.checkNotNullParameter(aihdSection, "this$0");
                if (!e8k.g()) {
                    AihdStatus aihdStatus = (AihdStatus) han.b(aihdSection.j, "AihdVM/Status");
                    kg8.c("AihdSection", 3, new AihdSection.c(aihdStatus));
                    if (aihdStatus == null) {
                        i = -1;
                    } else {
                        i = AihdSection.a.f14740a[aihdStatus.ordinal()];
                    }
                    vpa vpa = aihdSection.j;
                    if (i == 1 || i == 2) {
                        han.e(vpa, "AihdVM/VmBean", new ub0(AihdVmAction.CANCEL));
                        return;
                    } else if (i == 3) {
                        kg8.c("AihdSection", 3, sa0.INSTANCE);
                        han.e(vpa, "AihdVM/VmBean", new ub0(AihdVmAction.EXECUTE));
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 3:
                lyh.a.a((byh) obj, view);
                return;
            case 4:
                AllItemPanelFragment.M1((AllItemPanelFragment) obj, view);
                return;
            default:
                Toolkit.inflatePalette$lambda$21((Toolkit) obj, view);
                return;
        }
    }
}
