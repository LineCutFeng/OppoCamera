package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class zif extends Lambda implements Function1<fvm, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zif(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(fvm fvm) {
        invoke(fvm);
        return Unit.INSTANCE;
    }

    public final void invoke(fvm fvm) {
        PhotoContainerSection.d0(this.this$0);
    }
}
