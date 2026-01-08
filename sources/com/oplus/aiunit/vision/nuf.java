package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class nuf extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoFunctionalSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nuf(PhotoFunctionalSection photoFunctionalSection) {
        super(1);
        this.this$0 = photoFunctionalSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        PhotoFunctionalSection.a0(this.this$0);
    }
}
