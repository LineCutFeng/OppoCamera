package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PlaybackControlType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PhotoPlaybackViewModel$subscribeStatesFromViewModel$8\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1774:1\n1#2:1775\n*E\n"})
/* loaded from: classes8.dex */
public final class rsg extends Lambda implements Function1<PhotoPageTransitionManager.b, Unit> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rsg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(1);
        this.this$0 = photoPlaybackViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageTransitionManager.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageTransitionManager.b bVar) {
        PhotoPlaybackViewModel photoPlaybackViewModel = this.this$0;
        npg npg = photoPlaybackViewModel.D;
        photoPlaybackViewModel.getClass();
        nia a2 = npg.a(PlaybackControlType.LOCAL_PLAYBACK);
        if (!a2.isPlaying()) {
            a2 = null;
        }
        if (a2 != null) {
            a2.j(PlaybackState.PAUSED, PlaybackRequest.PAUSE);
        }
    }
}
