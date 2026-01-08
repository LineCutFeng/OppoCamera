package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.basebiz.uikit.activity.PermissionsGuideActivity;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class km2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6376a;
    public final /* synthetic */ Object b;

    public /* synthetic */ km2(Object obj, int i) {
        this.f6376a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f6376a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.initMINIView$lambda$29$lambda$28((COUIUserStatementDialog) obj, view);
                return;
            default:
                int i2 = PermissionsGuideActivity.F;
                ((PermissionsGuideActivity) obj).i0();
                return;
        }
    }
}
