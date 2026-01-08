package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsInfoSection.kt */
/* loaded from: classes9.dex */
public final class apf extends Lambda implements Function1<e, Unit> {
    final /* synthetic */ PhotoDetailsInfoSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public apf(PhotoDetailsInfoSection photoDetailsInfoSection) {
        super(1);
        this.this$0 = photoDetailsInfoSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(e eVar) {
        invoke(eVar);
        return Unit.INSTANCE;
    }

    public final void invoke(e eVar) {
        this.this$0.j0("photoDecorationVisibility");
    }
}
