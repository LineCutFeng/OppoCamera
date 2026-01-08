package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView;

/* compiled from: PhotoDetailsCardViewManager.kt */
/* loaded from: classes9.dex */
public final class bof implements PhotoDetailsBaseCardView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dof f2455a;

    public bof(dof dof) {
        this.f2455a = dof;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView.a
    public final void onClick() {
        dof dof = this.f2455a;
        if (!dof.a(dof)) {
            dof.b(dof);
        } else if (!fy6.c()) {
            dof.b(dof);
        } else {
            dof.c(dof);
            dof.o = "JUMP_TO_FILE_MANAGER_RECEIVER_TYPE";
            fy6.d();
        }
    }
}
