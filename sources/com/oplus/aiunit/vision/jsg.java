package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PlaybackControlType;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class jsg extends Lambda implements Function1<AVController, Unit> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jsg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(1);
        this.this$0 = photoPlaybackViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AVController aVController) {
        invoke(aVController);
        return Unit.INSTANCE;
    }

    public final void invoke(AVController aVController) {
        npg npg = this.this$0.D;
        PlaybackControlType playbackControlType = PlaybackControlType.CASTING_PLAYBACK;
        if (aVController == null) {
            aVController = AVController.a.f15530a;
        }
        npg.getClass();
        Intrinsics.checkNotNullParameter(playbackControlType, "playbackControlType");
        Intrinsics.checkNotNullParameter(aVController, "avController");
        npg.a(playbackControlType).i(aVController);
    }
}
