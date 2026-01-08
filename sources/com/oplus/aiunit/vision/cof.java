package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView;

/* compiled from: PhotoDetailsCardViewManager.kt */
/* loaded from: classes9.dex */
public final class cof implements PhotoDetailsBaseCardView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dof f2927a;

    public cof(dof dof) {
        this.f2927a = dof;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView.a
    public final void onClick() {
        dof dof = this.f2927a;
        if (!dof.a(dof)) {
            dof.d(dof);
        } else if (!fy6.c()) {
            dof.d(dof);
        } else {
            dof.c(dof);
            dof.o = "START_ALBUM_SET_RECEIVER_TYPE";
            fy6.d();
        }
    }
}
