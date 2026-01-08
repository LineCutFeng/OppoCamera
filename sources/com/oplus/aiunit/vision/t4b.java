package com.oplus.aiunit.vision;

import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;

/* compiled from: IntegratePermissionManager.kt */
/* loaded from: classes8.dex */
public final class t4b implements COUIUserStatementDialog.OnButtonClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IntegratePermissionManager f10209a;

    public t4b(IntegratePermissionManager integratePermissionManager) {
        this.f10209a = integratePermissionManager;
    }

    @Override // com.coui.appcompat.statement.COUIUserStatementDialog.OnButtonClickListener
    public final void onBottomButtonClick() {
        IntegratePermissionManager integratePermissionManager = this.f10209a;
        COUIUserStatementDialog cOUIUserStatementDialog = integratePermissionManager.k;
        if (cOUIUserStatementDialog != null) {
            cOUIUserStatementDialog.dismiss();
        }
        integratePermissionManager.h(false);
    }

    @Override // com.coui.appcompat.statement.COUIUserStatementDialog.OnButtonClickListener
    public final void onExitButtonClick() {
        IntegratePermissionManager integratePermissionManager = this.f10209a;
        COUIUserStatementDialog cOUIUserStatementDialog = integratePermissionManager.k;
        if (cOUIUserStatementDialog != null) {
            cOUIUserStatementDialog.dismiss();
        }
        integratePermissionManager.k(false);
    }
}
