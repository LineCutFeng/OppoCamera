package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class wqf extends Lambda implements Function1<d.c, Unit> {
    final /* synthetic */ PhotoDetailsPanelSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        super(1);
        this.this$0 = photoDetailsPanelSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(d.c cVar) {
        boolean z = true;
        if (!(cVar != null && cVar.a(d.c.C0975d.b))) {
            if (!(cVar != null && cVar.a(d.c.b.b))) {
                z = false;
            }
        }
        if (z && !this.this$0.g0()) {
            PhotoDetailsPanelSection.a0(this.this$0);
        }
    }
}
