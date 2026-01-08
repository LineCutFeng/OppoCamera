package com.oplus.aiunit.vision;

import com.coui.appcompat.snackbar.COUISnackBar;

/* compiled from: EditorAiFilterUIController.kt */
/* loaded from: classes10.dex */
public final class vb6 implements COUISnackBar.OnStatusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ub6 f11174a;

    public vb6(ub6 ub6) {
        this.f11174a = ub6;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onDismissed(COUISnackBar cOUISnackBar) {
        this.f11174a.F = false;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onShown(COUISnackBar cOUISnackBar) {
    }
}
