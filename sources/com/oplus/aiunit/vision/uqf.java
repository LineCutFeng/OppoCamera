package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class uqf extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoDetailsPanelSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        super(1);
        this.this$0 = photoDetailsPanelSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        PhotoDetailsPanelSection photoDetailsPanelSection = this.this$0;
        Intrinsics.checkNotNull(num);
        PhotoDetailsPanelSection.h0(photoDetailsPanelSection, num.intValue(), 0, 2);
    }
}
