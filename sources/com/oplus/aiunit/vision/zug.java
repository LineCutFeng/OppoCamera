package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class zug implements d.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ yug f13145a;

    public zug(yug yug) {
        this.f13145a = yug;
    }

    @Override // com.oplus.gallery.photopager.d.a
    public final void a(int i, Object obj, boolean z, boolean z2) {
        boolean z3;
        yug yug = this.f13145a;
        d p = yug.p();
        if (p == null || i != p.b) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            if (z2) {
                yug.y(null);
            }
            if (yug.o() && yug.r() && z2) {
                yug.u(yug.r(), yug.o(), false, true);
            }
        }
    }
}
