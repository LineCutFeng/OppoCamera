package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class tgg extends Lambda implements Function1<Unit, Unit> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tgg(PhotoOliveSection photoOliveSection) {
        super(1);
        this.this$0 = photoOliveSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
        invoke(unit);
        return Unit.INSTANCE;
    }

    public final void invoke(Unit unit) {
        if (Intrinsics.areEqual(this.this$0.D().M().g.getValue(), Boolean.TRUE)) {
            kim.g(R$string.photopage_playback_failed);
        }
    }
}
