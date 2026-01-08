package com.oplus.gallery.foundation.ui.widget;

import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.gallery.foundation.ui.widget.BlockingSnackBar;

/* compiled from: BlockingSnackBar.kt */
/* loaded from: classes9.dex */
public final class a implements COUISnackBar.OnStatusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BlockingSnackBar f14046a;

    public a(BlockingSnackBar blockingSnackBar) {
        this.f14046a = blockingSnackBar;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onDismissed(COUISnackBar cOUISnackBar) {
        BlockingSnackBar blockingSnackBar = this.f14046a;
        BlockingSnackBar.a aVar = blockingSnackBar.c;
        if (aVar != null) {
            aVar.a(blockingSnackBar);
        }
        blockingSnackBar.a();
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onShown(COUISnackBar cOUISnackBar) {
        BlockingSnackBar blockingSnackBar = this.f14046a;
        BlockingSnackBar.a aVar = blockingSnackBar.c;
        if (aVar != null) {
            aVar.b(blockingSnackBar);
        }
    }
}
