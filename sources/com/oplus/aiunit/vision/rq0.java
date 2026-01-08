package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.playback.AlterPlaybackThumbProgressController;
import com.oplus.gallery.photo_page.widget.seekbar.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlterPlaybackThumbProgressController.kt */
/* loaded from: classes9.dex */
public final class rq0 extends Lambda implements Function1<c, Unit> {
    final /* synthetic */ AlterPlaybackThumbProgressController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rq0(AlterPlaybackThumbProgressController alterPlaybackThumbProgressController) {
        super(1);
        this.this$0 = alterPlaybackThumbProgressController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(c cVar) {
        this.this$0.c.setSliceRetrieverFactory(cVar);
    }
}
