package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class pvg implements b.AbstractC0835b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vvg.h f8711a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ d c;

    public /* synthetic */ pvg(vvg.h hVar, jwg jwg, d dVar) {
        this.f8711a = hVar;
        this.b = jwg;
        this.c = dVar;
    }

    @Override // com.oplus.gallery.photo_page.ui.b.AbstractC0835b
    public final void a(kxg kxg) {
        kbf kbf = (kbf) kxg;
        vvg.h hVar = this.f8711a;
        Intrinsics.checkNotNullParameter(hVar, "$slotViewData");
        Function1 function1 = this.b;
        Intrinsics.checkNotNullParameter(function1, "$setSlotStateFunc");
        d dVar = this.c;
        Intrinsics.checkNotNullParameter(dVar, "$this_setupPhotoCastingOverlay");
        Intrinsics.checkNotNullParameter(kbf, "photoCastingOverlay");
        hVar.f = kbf;
        function1.invoke(kbf);
        dVar.c(kbf);
    }
}
