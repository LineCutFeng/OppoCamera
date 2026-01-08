package com.oplus.aiunit.vision;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class pqh extends Lambda implements Function1<PresentationContentViewModel.g, Unit> {
    final /* synthetic */ kqh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pqh(kqh kqh) {
        super(1);
        this.this$0 = kqh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PresentationContentViewModel.g gVar) {
        invoke(gVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PresentationContentViewModel.g gVar) {
        boolean z = false;
        if (gVar != null) {
            PresentationContentViewModel.h hVar = gVar.b;
            if (hVar == null || !hVar.isContentEquals(gVar.f13747a)) {
                z = true;
            }
        }
        if (z) {
            this.this$0.g(null);
            this.this$0.m.b.j(PlaybackState.PLAYING, PlaybackRequest.INITIALIZE);
        }
    }
}
