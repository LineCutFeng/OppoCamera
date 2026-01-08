package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vk2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11302a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vk2(Object obj, int i) {
        this.f11302a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f11302a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUIPopupListWindow) obj).lambda$createContentView$0(view);
                return;
            case 1:
                COUIUserStatementDialog.k((COUIUserStatementDialog) obj, view);
                return;
            case 2:
                zyh.a((byh) obj, view);
                return;
            default:
                Toolkit.resetExtraMenuDialog$lambda$17$lambda$16$lambda$12((Toolkit) obj, view);
                return;
        }
    }
}
