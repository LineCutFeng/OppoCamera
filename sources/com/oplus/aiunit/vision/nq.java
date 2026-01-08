package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kq;
import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class nq implements MediaStoreScannerHelper.d, b.AbstractC0835b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f7711a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nq(Object obj, Object obj2) {
        this.f7711a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.gallery.photo_page.ui.b.AbstractC0835b
    public final void a(kxg kxg) {
        String str;
        vvg.h hVar = (vvg.h) this.f7711a;
        d dVar = (d) this.b;
        lpf lpf = (lpf) kxg;
        Intrinsics.checkNotNullParameter(hVar, "$slotViewData");
        Intrinsics.checkNotNullParameter(dVar, "$this_setupPhotoDetailOverlay");
        Intrinsics.checkNotNullParameter(lpf, "photoDetailsOverlay");
        hVar.i = lpf;
        lpf.e = dVar;
        PhotoItemViewData photoItemViewData = hVar.b;
        if (photoItemViewData != null) {
            str = photoItemViewData.c;
        } else {
            str = null;
        }
        lpf.d = str;
        dVar.c(lpf);
    }

    @Override // com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.d
    public final void b() {
        oq.a((kq) this.f7711a, (kq.c) this.b);
    }
}
