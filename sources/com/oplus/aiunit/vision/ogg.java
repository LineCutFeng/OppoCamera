package com.oplus.aiunit.vision;

import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class ogg implements COUISnackBar.OnStatusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoOliveSection f8038a;

    public ogg(PhotoOliveSection photoOliveSection) {
        this.f8038a = photoOliveSection;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onDismissed(COUISnackBar cOUISnackBar) {
        this.f8038a.h = null;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onShown(COUISnackBar cOUISnackBar) {
    }
}
