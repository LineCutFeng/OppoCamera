package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ovg implements b.AbstractC0835b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vvg.h f8245a;
    public final /* synthetic */ vvg b;
    public final /* synthetic */ d c;

    public /* synthetic */ ovg(d dVar, vvg.h hVar, vvg vvg) {
        this.f8245a = hVar;
        this.b = vvg;
        this.c = dVar;
    }

    @Override // com.oplus.gallery.photo_page.ui.b.AbstractC0835b
    public final void a(kxg kxg) {
        w0h w0h = (w0h) kxg;
        vvg.h hVar = this.f8245a;
        Intrinsics.checkNotNullParameter(hVar, "$slotViewData");
        vvg vvg = this.b;
        Intrinsics.checkNotNullParameter(vvg, "this$0");
        d dVar = this.c;
        Intrinsics.checkNotNullParameter(dVar, "$this_setupPhotoTipsOverlay");
        Intrinsics.checkNotNullParameter(w0h, "photoTipsOverlay");
        vvg.getClass();
        if (!Intrinsics.areEqual(hVar, vvg.t(dVar))) {
            kg8.i("PhotoSlotLoadingProxy", new nwg(dVar, hVar, vvg), 2);
        } else if (!vvg.v(hVar)) {
            kg8.i("PhotoSlotLoadingProxy", new owg(dVar, hVar), 2);
        } else {
            kg8.i("PhotoSlotLoadingProxy", new pwg(dVar, hVar), 2);
            hVar.g = w0h;
            w0h.a();
            w0h.f11514a.setVisibility(0);
            dVar.c(w0h);
        }
    }
}
