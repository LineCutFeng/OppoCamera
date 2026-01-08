package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class qdg extends Lambda implements Function1<bg2, Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qdg(PhotoMenuSection photoMenuSection) {
        super(1);
        this.this$0 = photoMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(bg2 bg2) {
        invoke(bg2);
        return Unit.INSTANCE;
    }

    public final void invoke(bg2 bg2) {
        x4a x4a = (x4a) this.this$0.h.getValue();
        Intrinsics.checkNotNull(x4a, "null cannot be cast to non-null type com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoBubbleWindowDecoration");
        ((saf) x4a).b = bg2;
        ((x4a) this.this$0.h.getValue()).e();
    }
}
