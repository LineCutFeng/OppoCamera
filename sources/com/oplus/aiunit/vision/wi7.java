package com.oplus.aiunit.vision;

import com.coui.appcompat.statement.COUIUserStatementDialog;

/* compiled from: ExportPermissionManager.kt */
/* loaded from: classes8.dex */
public final class wi7 implements COUIUserStatementDialog.OnButtonClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ si7 f11705a;

    public wi7(si7 si7) {
        this.f11705a = si7;
    }

    @Override // com.coui.appcompat.statement.COUIUserStatementDialog.OnButtonClickListener
    public final void onBottomButtonClick() {
        si7 si7 = this.f11705a;
        COUIUserStatementDialog cOUIUserStatementDialog = si7.c;
        if (cOUIUserStatementDialog != null) {
            cOUIUserStatementDialog.dismiss();
        }
        si7.a(si7, true);
    }

    @Override // com.coui.appcompat.statement.COUIUserStatementDialog.OnButtonClickListener
    public final void onExitButtonClick() {
        si7 si7 = this.f11705a;
        COUIUserStatementDialog cOUIUserStatementDialog = si7.c;
        if (cOUIUserStatementDialog != null) {
            cOUIUserStatementDialog.dismiss();
        }
        si7.a(si7, false);
    }
}
